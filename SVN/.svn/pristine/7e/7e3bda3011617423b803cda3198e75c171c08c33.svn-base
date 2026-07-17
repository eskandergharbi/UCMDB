package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingRatioVw;
import com.nettom.ace.ucmdb.domain.model.network.QMultiplexingRatioVw;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MuxRatioServerCsvHandler extends ServerCsvHandler {
	protected List<List<String>> lineList;
	private static final Log log = LogFactory.getLog(MuxRatioServerCsvHandler.class);
	
	public MuxRatioServerCsvHandler(Attribute[] attributes, String versionId) {
		
		super(attributes, versionId );
		lineList = new ArrayList<List<String>>();
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if(valueTab != null)
		{
			try
			{
				String nodeType = valueTab[0];
				String objectId = valueTab[1];
				String applyMux = valueTab[2];
				String muxMode = valueTab[3];
				String muxRatio = valueTab[4];
				String af11MuxRatio = valueTab[5];
				String af12MuxRatio = valueTab[6];
				String beMuxRatio = valueTab[7];
				String muxParam1 = valueTab[8];
				String muxParam2 = valueTab[9];
				if(nodeType == null || nodeType.isEmpty() || objectId == null || objectId.isEmpty())
				{
					addError( " Node type and object id must be filled!\n",Category.ERROR_CATEGORY, _lineNumber);
					return;
				}
				
				MultiplexingRatioVw telNode = UcmdbServiceProvider.getInstance().getMultiplexingRatioVwService()
						.findAnyMatching(QMultiplexingRatioVw.multiplexingRatioVw.versionId.eq(versionId)
								.and(QMultiplexingRatioVw.multiplexingRatioVw.objectId.eq(objectId)
										.and(QMultiplexingRatioVw.multiplexingRatioVw.neType.eq(nodeType)))).stream().findFirst().orElse(null);
						
				
				if(telNode == null)
				{
					addError( " Node not found\n",Category.ERROR_CATEGORY, _lineNumber);
					return;
				}
				/*if(!(telNode instanceof MultiplexingNode<?>))
				{
					buffer.append(_lineNumber + ": The multiplexing can't be applied on the node " + telNode.getNptName() + " \n");
					return;
				}*/
				if(applyMux == null || applyMux.isEmpty() || (!applyMux.trim().equalsIgnoreCase("yes") && !applyMux.trim().equalsIgnoreCase("no")))
				{
					addError( "The apply mux param must be yes or no \n",_lineNumber);
					return;
				}
				if(applyMux.trim().equalsIgnoreCase("yes"))
				{
				if(muxMode == null || muxMode.isEmpty()
				        || (!muxMode.trim().equalsIgnoreCase(MultiplexingMode.MULTIPLEXING_PER_COS.toString()) && !muxMode.trim().equalsIgnoreCase(MultiplexingMode.RULE_BASED.toString())))
				{
					addError( " The multiplexing mode param is not defined \n",_lineNumber);
					return;
				}
					if(muxMode.trim().equalsIgnoreCase(MultiplexingMode.MULTIPLEXING_PER_COS.toString()))
					{
				if(!checkParam(muxRatio, 0, 100))
				{
					addError( " The general mux ratio param must be a number between 0 and 100\n",_lineNumber);
					return;
				}
				if(!checkParam(af11MuxRatio, 0, 100))
				{
					addError( ": The Af11 mux ratio param must be a number between 0 and 100\n",_lineNumber);
					return;
				}
				if(!checkParam(af12MuxRatio, 0, 100))
				{
					addError( " The Af12 mux ratio param must be a number between 0 and 100\n",_lineNumber);
					return;
				}
				if(!checkParam(beMuxRatio, 0, 100))
				{
					addError(   "The BE ratio param must be a number between 0 and 100\n",_lineNumber);
					return;
				}
					}
					else
					{
				if(!checkParam(muxParam1, 0, 1))
				{
					addError( " The mux param 1 must be a number between 0 and 1\n",_lineNumber);
					return;
				}
				if(!checkParam(muxParam2, 0, 1))
				{
					addError(" The mux param 2 must be a number between 0 and 1\n",_lineNumber);
					return;
				}
				}
				}

					List<String> values = new ArrayList<String>();
					
					values.add(0, telNode.getId());
					values.add(1, applyMux.trim());
					values.add(2, muxMode.trim());
					values.add(3, muxRatio.trim());
					values.add(4, af11MuxRatio.trim());
					values.add(5, af12MuxRatio.trim());
					values.add(6, beMuxRatio.trim());
					values.add(7, muxParam1.trim());
					values.add(8, muxParam2.trim());
					lineList.add(values);

			}
			catch(Exception e)
			{
				log.error(e);
			}
		}
	}
	
	@Override
	public void endDocument() {
		
		if(lineList.size() != 0)
		{
			try
			{
				Set<String> nodes = new HashSet<String>();
				for(List<String> values: lineList)
				{
					MultiplexingRatioVw node = UcmdbServiceProvider.getInstance().getMultiplexingRatioVwService()
							.findAnyMatching(QMultiplexingRatioVw.multiplexingRatioVw.versionId.eq(versionId)
									.and(QMultiplexingRatioVw.multiplexingRatioVw.id.eq(values.get(0)))).stream().findFirst().orElse(null);
							
					
					MultiplexingNode<?> muxNode = (MultiplexingNode<?>) copy(node);
					if(muxNode != null)
					{
					boolean applyMux = values.get(1).equalsIgnoreCase("yes") ? true : false;
					MultiplexingMode muxMode = MultiplexingMode.MULTIPLEXING_PER_COS;
						if(values.get(2).equalsIgnoreCase(MultiplexingMode.RULE_BASED.toString()))
							muxMode = MultiplexingMode.RULE_BASED;
						
						float muxRatio = 100;
						float af11MuxRatio = 100;
						float af12MuxRatio = 100;
						float beMuxRatio = 100;
						float muxParam1 = 0.2f;
						float muxParam2 = 0.8f;
						if(applyMux)
						{
							if(muxMode == MultiplexingMode.MULTIPLEXING_PER_COS)
							{
								muxRatio = Float.valueOf(values.get(3));
								af11MuxRatio = Float.valueOf(values.get(4));
								af12MuxRatio = Float.valueOf(values.get(5));
								beMuxRatio = Float.valueOf(values.get(6));
							}
							else
							{
								muxParam1 = Float.valueOf(values.get(7));
								muxParam2 = Float.valueOf(values.get(8));
							}
						}
						muxNode.setAf11MuxRatio((long)af11MuxRatio);
						muxNode.setAf12MuxRatio((long)af12MuxRatio);
						muxNode.setBeMuxRatio((long)beMuxRatio);
						muxNode.setMultiplexingRatio(muxRatio);
						muxNode.setMultiplexingMode(muxMode);
						muxNode.setApplyMux(applyMux);
						muxNode.setMuxParam1(muxParam1);
						muxNode.setMuxParam2(muxParam2);
						try
						{
							if(versionService.updateMultiplexingNodeRatio(muxNode, result, versionId))
								nodes.add(muxNode.getID_NPT());
						}
						catch(UcmdbException e)
						{
							addError(e.getMessage() + "\n", e.getCat(), e.getMessage());
						}
					}
				}
			/*	result = new TrafficDimensionResult();
				result.addTraffic(trafficManager.redimensionNodes(nodes, versionId, result.getTrafficRows(), result.getTrafficRowsToDelete()));
				result.addTraffic(trafficManager.deleteTrafficRow(result.getTrafficRowsToDelete(), versionId));
				trafficManager.processAfterDimension(result, versionId);*/
				
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.unexpectedError.redimension", Category.UNEXPECTED_ERROR_INREDIMENSION);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	
	private MultiplexingNode<?> copy(MultiplexingRatioVw node) {
		if(node.getNeType().equals(PossibleNodeType.ADM.toString())) {
			Adm adm=UcmdbServiceProvider.getInstance().getAdmService().loadById(node.getId());
			return adm.copy();
		}
		if(node.getNeType().equals(PossibleNodeType.IDU.toString())) {
			Idu idu=UcmdbServiceProvider.getInstance().getIduService().loadById(node.getId());
			return idu.copy();
		}
		if(node.getNeType().equals(PossibleNodeType.ATMSwitch.toString())) {
			AtmSwitch atmSwitch=UcmdbServiceProvider.getInstance().getAtmSwitchServcie().loadById(node.getId());
			return atmSwitch.copy();
		}
		if(node.getNeType().equals(PossibleNodeType.EthernetSwitch.toString())) {
			EthernetSwitch ethernetSwitch =UcmdbServiceProvider.getInstance().getEthernetSwitchService().loadById(node.getId());
			return ethernetSwitch.copy();
		}
		if(node.getNeType().equals(PossibleNodeType.Router.toString())) {
			Router router =UcmdbServiceProvider.getInstance().getRouterService().loadById(node.getId());
			return router.copy();
		}
		return null;
	}

	private boolean checkParam(String value, float min, float max) {
		try
		{
			float nb = Float.valueOf(value.trim());
			if(nb < min || nb > max)
				return false;
		}
		catch(NumberFormatException e)
		{
			return false;
		}
		return true;
	}
}
