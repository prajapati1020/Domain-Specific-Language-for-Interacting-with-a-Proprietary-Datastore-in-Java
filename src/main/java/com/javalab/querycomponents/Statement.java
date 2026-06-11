package com.javalab.querycomponents;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonRootName;

@JsonRootName(value = "statement")
public class Statement{
	
	private List<Must> must;
	private List<Should> should;
	private Result result;


	public Statement() {
		must = new ArrayList<Must>();
		should = new ArrayList<Should>();
		result = new Result();


	}

	public Result getResult() {
		return result;
	}

	public void addSortOn(String field, String order) {
		this.result.addSortCondition(field, order);
	}

	public void addLimit(int limitCondition) {
		this.result.setLimit(limitCondition);
	}

	public List<Must> getMust() {
		return must;
	}

	public void setMust(List<Must> must) {
		this.must = must;
	}

	public List<Should> getShould() {
		return should;
	}

	public void setShould(List<Should> should) {
		this.should = should;
	}

	public void addMust(Must m) {
		this.must.add(m);
	}


	public void addShould(Should s) {
		this.should.add(s);
	}

	
	



}
