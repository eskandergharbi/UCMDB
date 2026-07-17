package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.postgresql.translation.messages_bg;
import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.service.OperatorService;

public class OperatorServerCsvHandler extends ServerCsvHandler{
	
	@Autowired
	private OperatorService operatorService;
	
	public OperatorServerCsvHandler(Attribute[] attribute, String versionId, OperatorService operatorService) {
		super(attribute, versionId);
		this.operatorService = operatorService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String name = valueTab[0];
				String color = valueTab[1];
				
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				if(operatorService.findByName(name) == null)
				{
					try
					{
						operatorService.testOperator(name, color);
					}
					catch(UcmdbException e)
					{
						isOk = false;
						message.append(e.getMessage());
						addError(e.getMessage(), NeTypes.OPERATOR, e.getCat());
					}
				}
				
				result = isOk && test(name, color, message);
			
				if(!result && isOk)
					addError(UcmdbI18nManager.getTextParam("ucmdb.error.handler.operator.exist", name), NeTypes.OPERATOR, Category.NE_AlREADY_EXIST);
				if(result == false)
					message.append(UcmdbI18nManager.getTextParam("ucmdb.error.handler.operator.exist", name));
				else
				{
					List<String> operator = new ArrayList<String>();
					operator.add(0, name);
					operator.add(1, color);
					lineList.add(operator);
				}
			}
			catch(Exception e)
			{
				getLogger().getName();
			}
		}
	}
	
	@Override
	public void endDocument() {

	    if (lineList == null || lineList.isEmpty()) {
	        return;
	    }

	    for (int i = 0; i < lineList.size(); i++) {

	        List<String> link = lineList.get(i);
	        if (link == null || link.isEmpty()) {
	            continue;
	        }

	        String operatorName = link.get(0);
	        String color = link.size() > 1 ? link.get(1) : null;

	        try {
	            Operator operator = operatorService.findByName(operatorName);
	            if (operator != null) {
	                addError(
	                    UcmdbI18nManager.getTextParam(
	                        "ucmdb.exception.operator.samename", operatorName
	                    ),
	                    NeTypes.OPERATOR,
	                    Category.NE_AlREADY_EXIST
	                );
	                continue;
	            }

	            Operator addedObject = operatorService.createOperator(
	                operatorName,
	                color,
	                false
	            );


	        } catch (UcmdbException e) {
	         
	            addError(
	                e.getMessage(),
	                NeTypes.OPERATOR,
	                e.getCat()
	            );

	        } catch (Exception e) {
	          
	            String msg = UcmdbI18nManager.getText(
	                "ucmdb.exception.unexpectedError"
	            );
	            addError(
	                msg,
	                NeTypes.OPERATOR,
	                Category.UNEXPECTED_ERROR_INREDIMENSION
	            );
	        }
	    }

	    try {
	        trafficManager.processAfterDimension(result, versionId);
	    } catch (Exception e) {
	        String msg = UcmdbI18nManager.getText(
	            "ucmdb.exception.unexpectedError.redimension"
	        );
	        addError(
	            msg,
	            NeTypes.OPERATOR,
	            Category.UNEXPECTED_ERROR_INREDIMENSION
	        );
	    }

	    if (!getErrorList().isEmpty()) {
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }
	}


}
