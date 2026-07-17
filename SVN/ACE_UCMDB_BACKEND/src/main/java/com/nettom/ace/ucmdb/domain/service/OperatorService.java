package com.nettom.ace.ucmdb.domain.service;

import java.awt.Color;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.QOperator;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.repository.version.OperatorRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class OperatorService extends FollowedEntityService<Operator, String, OperatorRepository> {

	public Operator findByName(String name) {
		return getJPAQueryFactory().selectFrom(QOperator.operator).where(QOperator.operator.name.equalsIgnoreCase(name)).fetchOne();
	}
	
	public void testOperator(String name, String color) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getText("ucmdb.exception.operator.missing.data");
		boolean added = true;
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.operator.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		
		if(color == null || color.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.operator.fillColor");
			cat = Category.MISSING_DATA;
			added = false;
		}
		
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}

	
	@Transactional
	public Operator createOperator(String operatorName, String color,Boolean defaultValue) throws UcmdbException {
		
		testOperatorColor(operatorName, NptUtils.getColorFromStringR_G_B(color));
		
		Operator operator = new Operator(getIdStatic());
		operator.setName(operatorName);
		operator.setColor(color);
		
		if (defaultValue) {
			updateDefaultOperator();
			operator.setIsDefault(true);
			}
			

		else
			operator.setIsDefault(false);
		
		save(operator);
		return operator;
	}
	
	private void updateDefaultOperator() 
	{
		BooleanExpression be = QOperator.operator.isDefault.eq(true);
	
		Operator defaultOperator = findAnyMatching(QOperator.operator.isDefault.eq(be))
				.stream().findFirst().orElse(null);
		if (defaultOperator != null) {
			defaultOperator.setIsDefault(false);
		}				
	}
	
    public void testOperatorColor(String name, Color color) throws UcmdbException {
		
		String message = "";
		message += "\n";
		
		boolean added = true;
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.operator.missing.data", name);
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			added = false;
		}
		if(findByName(name) != null)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.operator.samename");
			
			added = false;
		}
		List<Operator> operators = findAll();
		if(getOperator(operators, color) != null)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.operator.samecolor");
			
			added = false;
		}
		if(name != null && name.length() > 255)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.operator.name.less.characters");
			
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			throw e;
		}
	}
	
    private Operator getOperator(Collection<Operator> operators, Color color) {
		Iterator<Operator> operatorIterator = operators.iterator();
		while (operatorIterator.hasNext())
		{
			Operator aOperator = operatorIterator.next();
			if(aOperator != null)
				if(aOperator.getColor() != null)
				{
					Color opColor = NptUtils.getColorFromStringR_G_B(aOperator.getColor());
					if(opColor != null)
						if(opColor.equals(color))
							return aOperator;
				}
		}
		return null;
	}
}
