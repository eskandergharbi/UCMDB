package com.nettom.ace.ucmdb.domain.service.common;	

/*
 * Créé le 29 sept. 2005
 *
 */

/**
 * @author AJOUZ interface pour les classes qui reçoivent les messages du
 *         parseur
 */
public interface ICsvHandler {

	/***
	 * Signale le début du parsing fichier
	 */
	public void startDocument();

	/**
	 * appelé pour chaque ligne dans le fichier csv
	 * @param champs
	 */
	public void line(String[] _cols, int _lineNumber);

	/**
	 * Signale la fin du parsing 
	 *
	 */
	public void endDocument();
	
	
	/**
	 * 
	 * @param e
	 */
	public void error(Exception _e);
}

