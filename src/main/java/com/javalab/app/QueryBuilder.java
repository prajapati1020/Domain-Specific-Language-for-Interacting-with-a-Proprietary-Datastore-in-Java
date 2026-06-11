package com.javalab.app;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.javalab.querycomponents.Query;
import com.javalab.querycomponents.Statement;
import com.javalab.querycomponents.Match;
import com.javalab.querycomponents.Must;
import com.javalab.querycomponents.Should;
import com.javalab.querycomponents.NotMatch;
import com.javalab.querycomponents.Result;

public class QueryBuilder {

	Query query;
	Statement statement;

	public static String jsonQuery;


	private QueryBuilder(Builder builder)

	{
		
	}

	public static class Builder {

		Query query;

		Statement statement;

		public Builder() {

			this.query = new Query();

		}

		public Builder statement() {

			this.statement = new Statement();
			this.query.setStatement(statement);
			return this;

		}

		public Builder mustMatch(String key, String val) {

			Match m =  new Match(key,val);
			Must must = new Must();
			must.setMatchCondition(m);
			this.statement.addMust(must);
			return this;

		}

		public Builder mustNotMatch(String key, String val) {
			
			NotMatch m = new NotMatch(key,val);
			Must must = new Must();
			must.setNotMatchCondition(m);
			this.statement.addMust(must);
			return this;

		}
		
		public Builder shouldMatch(String key, String val) {

			Match m = new Match(key, val);
			Should should = new Should();
			should.setMatchCondition(m);
			this.statement.addShould(should);

			return this;

		}
		
		public Builder shouldNotMatch(String key, String val) {

			NotMatch nm = new NotMatch(key, val);
			Should should = new Should();
			should.setNotMatchCondition(nm);
			this.statement.addShould(should);
			return this;

		}

		public Builder sort(String field, String order) {
			this.statement.addSortOn(field, order);
			return this;
		}

		public Builder limit(int limit) {
			this.statement.addLimit(limit);
			return this;
		}
		
		
		// TODO: Add additional required methods here to complete project requirements 

		
		public QueryBuilder getQuery() throws JsonProcessingException {

			QueryBuilder.jsonQuery = this.getQueryJson();
			return new QueryBuilder(this);

		}


		public String getQueryJson() throws JsonProcessingException {

			ObjectMapper mapper = new ObjectMapper();
			mapper.enable(SerializationFeature.WRAP_ROOT_VALUE);
			mapper.setSerializationInclusion(Include.NON_NULL);
			String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(this.query);
			return json;

		}





	}

}
