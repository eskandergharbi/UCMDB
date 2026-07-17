package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import org.hibernate.annotations.Where;

@Where(clause = "dtype='PassiveCatalog'")
public class InvPassiveCatalog extends InvPassiveElement {

	private static final long serialVersionUID = 1L;

}
