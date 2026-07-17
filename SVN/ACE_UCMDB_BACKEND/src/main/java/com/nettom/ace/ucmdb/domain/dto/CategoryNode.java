package com.nettom.ace.ucmdb.domain.dto;

import java.util.ArrayList;
import java.util.List;

public class CategoryNode {

	private final String name;
	private long count;
	private final List<CategoryNode> children = new ArrayList<>();

	public CategoryNode(String name, long count) {
		this.name = name;
		this.count = count;
	}

	public String getName() {
		return name;
	}

	public long getCount() {
		return count;
	}

	public List<CategoryNode> getChildren() {
		return children;
	}

	public void incrementCount(long v) {
		this.count += v;
	}

	public void addChild(CategoryNode child) {
		children.add(child);
	}
}