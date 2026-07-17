package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.QXpicLinkTraffic;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.XpicLinkTraffic;
import com.nettom.ace.ucmdb.domain.repository.network.XpicLinkTrafficRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;

@Service
public class XpicLinkTrafficService  extends FollowedEntityService<XpicLinkTraffic, String, XpicLinkTrafficRepository> {
	public void saveXpicLinkTraffic(TransmissionLink trLink, String versionId,boolean isSdhLink) throws 	UcmdbException {
		List<XpicLinkTraffic> xpicLinkTraffics = new ArrayList<XpicLinkTraffic>();
		List<XpicLinkTraffic> oldXpicLinkTraffics = findAnyMatching(QXpicLinkTraffic.xpicLinkTraffic.trLinkId.eq(trLink.getLinkId()).and
				(QXpicLinkTraffic.xpicLinkTraffic.versionId.eq(versionId)));
		if(trLink != null && !isSdhLink)
		{
			XpicLinkTraffic xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
			String tributary = "";
			int counter = 1;

			if(trLink.getTotalE1Links() != 0)
			{
				while (counter <= trLink.getTotalE1Links())
				{
					xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
					//					if(counter >= 1)
					//					{
					//						if(trLink.isEthernet())
					//							if(counter >= trLink.getTotalE1Links())
					//								tributary = "ETH " + (counter - trLink.getTotalE1Links() + 1);
					//							else
					//								tributary = "" + (counter + 1);
					tributary = counter + "";
					//					}
					if(!tributary.isEmpty())
					{
						xpicLinkTraffic.setTributary(tributary);
						xpicLinkTraffics.add(xpicLinkTraffic);
					}
					counter++;
				}
				//				if(trLink.isEthernet())
				//				{
				//					xpicLinkTraffic = new XpicLinkTraffic(addService.generateId());
				//					tributary = "ETH 1";
				//					xpicLinkTraffic.setTributary(tributary);
				//					xpicLinkTraffics.add(xpicLinkTraffic);
				//				}
			}
		}
		else if(trLink != null && isSdhLink)
		{
			XpicLinkTraffic xpicLinkTraffic = null;

			int VcNodeCounter = 1, stmCounter = 0;
			if(trLink.getVcCfgDescription() != null)
			{
				String[] stm1Configs = trLink.getVcCfgDescription().split(":");

				for (String stm1Config : stm1Configs)
				{
					String tributary = "";
					stmCounter++;
					VcNodeCounter = 1;

					// 1xVC4
					if("1".equals(stm1Config))
					{
						tributary = stmCounter + ":";

						if(!tributary.isEmpty())
						{
							xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
							xpicLinkTraffic.setTributary(tributary);
							xpicLinkTraffics.add(xpicLinkTraffic);
						}
					}
					// 3xVC3
					else if("1,1,1".equals(stm1Config))
					{
						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							tributary = stmCounter + ":" + VcNodeCounter + "";
							VcNodeCounter++;

							if(!tributary.isEmpty())
							{
								xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
								xpicLinkTraffic.setTributary(tributary);
								xpicLinkTraffics.add(xpicLinkTraffic);
							}
						}
					}
					// 63xVC12
					else if("21,21,21".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							for (int i = 1; i <= 21; i++)
							{
								tributary = stmCounter + ":" + vc12Counter + "";
								vc12Counter++;

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
					// 21xVC12 1xVC3 21xVC12
					else if("21,1,21".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{

							if(tugCounter == 1 || tugCounter == 3)
							{
								for (int i = 1; i <= 21; i++)
								{
									tributary = stmCounter + ":" + vc12Counter + "";
									vc12Counter++;
									VcNodeCounter++;

									if(!tributary.isEmpty())
									{
										xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
										xpicLinkTraffic.setTributary(tributary);
										xpicLinkTraffics.add(xpicLinkTraffic);
									}
								}
							}
							else if(tugCounter == 2)
							{
								tributary = stmCounter + ":" + VcNodeCounter + "";
								vc12Counter += 21;
								VcNodeCounter++;

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
					// 21xVC12 21xVC12 1xVC3
					else if("21,21,1".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							if(tugCounter == 1 || tugCounter == 2)
							{
								for (int i = 1; i <= 21; i++)
								{
									tributary = stmCounter + ":" + vc12Counter + "";
									vc12Counter++;
									VcNodeCounter++;

									if(!tributary.isEmpty())
									{
										xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
										xpicLinkTraffic.setTributary(tributary);
										xpicLinkTraffics.add(xpicLinkTraffic);
									}
								}
							}
							else if(tugCounter == 3)
							{
								tributary = stmCounter + ":" + VcNodeCounter + "";

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
					// 1xVC3 21xVC12 21xVC12
					else if("1,21,21".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							if(tugCounter == 2 || tugCounter == 3)
							{
								for (int i = 1; i <= 21; i++)
								{
									tributary = stmCounter + ":" + vc12Counter + "";
									vc12Counter++;
									VcNodeCounter++;

									if(!tributary.isEmpty())
									{
										xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
										xpicLinkTraffic.setTributary(tributary);
										xpicLinkTraffics.add(xpicLinkTraffic);
									}
								}
							}
							else if(tugCounter == 1)
							{
								tributary = stmCounter + ":" + VcNodeCounter + "";
								vc12Counter += 21;
								VcNodeCounter++;

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
					// 1xVC3 1xVC3 21xVC12
					else if("1,1,21".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							if(tugCounter == 3)
							{
								for (int i = 1; i <= 21; i++)
								{
									tributary = stmCounter + ":" + vc12Counter + "";
									vc12Counter++;
									VcNodeCounter++;

									if(!tributary.isEmpty())
									{
										xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
										xpicLinkTraffic.setTributary(tributary);
										xpicLinkTraffics.add(xpicLinkTraffic);
									}
								}
							}
							else if(tugCounter == 1 || tugCounter == 2)
							{
								tributary = stmCounter + ":" + VcNodeCounter + "";
								vc12Counter += 21;
								VcNodeCounter++;

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
					// 21xVC12 1xVC3 1xVC3
					else if("21,1,1".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							if(tugCounter == 1)
							{
								for (int i = 1; i <= 21; i++)
								{
									tributary = stmCounter + ":" + vc12Counter + "";
									vc12Counter++;
									VcNodeCounter++;

									if(!tributary.isEmpty())
									{
										xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
										xpicLinkTraffic.setTributary(tributary);
										xpicLinkTraffics.add(xpicLinkTraffic);
									}
								}
							}
							else if(tugCounter == 2 || tugCounter == 3)
							{
								tributary = stmCounter + ":" + VcNodeCounter + "";
								vc12Counter += 21;
								VcNodeCounter++;

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
					// 1xVC3 21xVC12 1xVC3
					else if("1,21,1".equals(stm1Config))
					{
						int vc12Counter = 1;

						for (int tugCounter = 1; tugCounter <= 3; tugCounter++)
						{
							if(tugCounter == 2)
							{
								for (int i = 1; i <= 21; i++)
								{
									tributary = stmCounter + ":" + vc12Counter + "";
									vc12Counter++;
									VcNodeCounter++;

									if(!tributary.isEmpty())
									{
										xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
										xpicLinkTraffic.setTributary(tributary);
										xpicLinkTraffics.add(xpicLinkTraffic);
									}
								}
							}
							else if(tugCounter == 1 || tugCounter == 3)
							{
								tributary = stmCounter + ":" + VcNodeCounter + "";
								vc12Counter += 21;
								VcNodeCounter++;

								if(!tributary.isEmpty())
								{
									xpicLinkTraffic = new XpicLinkTraffic(getIdStatic());
									xpicLinkTraffic.setTributary(tributary);
									xpicLinkTraffics.add(xpicLinkTraffic);
								}
							}
						}
					}
				}
			}
		}
		saveAll(xpicLinkTraffics);
	}}
