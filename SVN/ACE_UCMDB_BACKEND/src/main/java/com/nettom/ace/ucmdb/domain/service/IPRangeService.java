package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPRange;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.repository.version.IPRangeRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IPRangeService extends FollowedEntityService<IPRange, String, IPRangeRepository> {

	private static final String _255IP = "255.255.255.255";
	
	public void _validateIPRangeFields(IPRange iprange, InvIPRange invIPRange) throws UcmdbException {

		if (iprange == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.exist"));
		}

		if (iprange.getRequester() == null || iprange.getRequester().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPRange.Requester.NotNull"));
		}

		if (iprange.getAssignedBy() == null || iprange.getAssignedBy().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPRange.AssignedBy.NotNull"));
		}

		if (iprange.getFromIP().contentEquals(iprange.getToIP())) {

			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPRange.cantbeequal"));
		}

		if (iprange.x() != null && iprange.x().equals(_255IP))
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPRange.mask.wrongEntry"));

		if (invIPRange.getRole() != null) {
			iprange.setRole(invIPRange.getRole());
		}
		
		NpsZone zone = null;
		String zoneName = invIPRange.getZoneName();
		if (zoneName != null && !zoneName.isEmpty()) {
			zone = UcmdbServiceProvider.getInstance().getNpsZoneService()
					.findAnyMatching(QNpsZone.npsZone.id.eq(invIPRange.getZoneId())
							.and(QNpsZone.npsZone.name.eq(zoneName))
							)
					.stream()
					.findFirst()
					.orElse(null);
		}
		iprange.setZone(zone.getId());
		
		Site site = null;
		if (invIPRange.getSiteName() != null && !IPStatus.UsedByNetwork.equals(invIPRange.getRangeStatus())) {
			 Site siteBean = UcmdbServiceProvider.getInstance().getSiteService()
			    		.findAnyMatching(
			    				QSite.site.name.eq(invIPRange.getSiteName())
			    				.and(QSite.site.version.eq(invIPRange.getVersionId()))
			    		)
			    		.stream()
			    		.findFirst()
			    		.orElse(null);
			    site = siteBean == null ? null : siteBean;
		}
		if (site != null) {
		    iprange.setSite(site.getId());
		}
		
		validateIpRange(iprange.getVersionId(), iprange.getFromIP(), iprange.getToIP(), invIPRange.getId());
	}

	public void validateIpRange(String versionId, String fromIp, String toIp, String id) throws UcmdbException {
		List<IPRange> overlappingRanges = getRepository().findOverlappingOrExactMatch(versionId, fromIp, toIp, id);

		if (!overlappingRanges.isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getText("exception.mplsService.ipsOfThisRange.belongToAnotherExistingRange"));
		}
	}
	public IPRange getSmallerIPRangeForIPAddress(String ipAddress, String versionId) {
		Collection<IPRange> allRanges = findAnyMatching(QIPRange.iPRange.versionId.eq(versionId));
		IPRange r = null;
		List<IPRange> ranges = new ArrayList<IPRange>();

		IPSubnetUtils utils = new IPSubnetUtils();

		// get all ranges that contains this ipAddress
		for (IPRange range : allRanges) {
			int fromIpInt = range.getFromIpInt();
			int toIpInt = range.getToIpInt();

			int add = utils.addressToInteger(ipAddress);

			if (add >= fromIpInt && add <= toIpInt)
				ranges.add(range);
		}

		Map<IPRange, Set<IPRange>> map;

		try {
			if (ranges.size() > 0) {
				map = getRangesMap(versionId, null);

				// the range that contains the minimum number of subRanges is the smaller one
				// for this ipAddress
				int min = map.get(ranges.get(0)).size();

				for (IPRange range : ranges)
					if (map.get(range).size() <= min) {
						min = map.get(range).size();
						r = range;
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return r;
	}


	public Map<IPRange, Set<IPRange>> getRangesMap(String versionId, IPRange newRange) throws Exception {
		Collection<IPRange> allRanges =findAnyMatching(QIPRange.iPRange.versionId.eq(versionId));

		// this parameter (newRange) is used in case of adding a new range , to take it
		// in consideration
		if (newRange != null)
			allRanges.add(newRange);

		Map<IPRange, Set<IPRange>> map = new HashMap<IPRange, Set<IPRange>>();

		for (IPRange range : allRanges) {

			Set<IPRange> subRanges = new HashSet<IPRange>();

			int from1 = range.getFromIpInt();
			int to1 = range.getToIpInt();

			for (IPRange range2 : allRanges) {
				if (range.equals(range2))
					continue;

				int from2 = range2.getFromIpInt();
				int to2 = range2.getToIpInt();

				if (from1 <= from2 && to1 >= to2)
					subRanges.add(range2);

			}
			map.put(range, subRanges);
		}

		return map;
	}
}
