package com.nettom.ace.ucmdb.domain.service.network.mpls.vpn;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRange;
import com.nettom.ace.ucmdb.domain.repository.network.mpls.vpn.VpnRangeRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;

@Service
public class VpnRangeService extends FollowedEntityService<VpnRange, String, VpnRangeRepository> {

}
