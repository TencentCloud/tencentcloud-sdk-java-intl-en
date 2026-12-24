/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWMCPToolDBConfig extends AbstractModel {

    /**
    * <p>Parameterized SQL template.</p>
    */
    @SerializedName("SqlTemplate")
    @Expose
    private String SqlTemplate;

    /**
    * <p>Executor parameter definition.</p>
    */
    @SerializedName("Params")
    @Expose
    private AIGWMCPToolDBParam [] Params;

    /**
    * <p>Database name parsed from the template.</p>
    */
    @SerializedName("Database")
    @Expose
    private String Database;

    /**
    * <p>Table name parsed from the template.</p>
    */
    @SerializedName("Table")
    @Expose
    private String Table;

    /**
     * Get <p>Parameterized SQL template.</p> 
     * @return SqlTemplate <p>Parameterized SQL template.</p>
     */
    public String getSqlTemplate() {
        return this.SqlTemplate;
    }

    /**
     * Set <p>Parameterized SQL template.</p>
     * @param SqlTemplate <p>Parameterized SQL template.</p>
     */
    public void setSqlTemplate(String SqlTemplate) {
        this.SqlTemplate = SqlTemplate;
    }

    /**
     * Get <p>Executor parameter definition.</p> 
     * @return Params <p>Executor parameter definition.</p>
     */
    public AIGWMCPToolDBParam [] getParams() {
        return this.Params;
    }

    /**
     * Set <p>Executor parameter definition.</p>
     * @param Params <p>Executor parameter definition.</p>
     */
    public void setParams(AIGWMCPToolDBParam [] Params) {
        this.Params = Params;
    }

    /**
     * Get <p>Database name parsed from the template.</p> 
     * @return Database <p>Database name parsed from the template.</p>
     */
    public String getDatabase() {
        return this.Database;
    }

    /**
     * Set <p>Database name parsed from the template.</p>
     * @param Database <p>Database name parsed from the template.</p>
     */
    public void setDatabase(String Database) {
        this.Database = Database;
    }

    /**
     * Get <p>Table name parsed from the template.</p> 
     * @return Table <p>Table name parsed from the template.</p>
     */
    public String getTable() {
        return this.Table;
    }

    /**
     * Set <p>Table name parsed from the template.</p>
     * @param Table <p>Table name parsed from the template.</p>
     */
    public void setTable(String Table) {
        this.Table = Table;
    }

    public AIGWMCPToolDBConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPToolDBConfig(AIGWMCPToolDBConfig source) {
        if (source.SqlTemplate != null) {
            this.SqlTemplate = new String(source.SqlTemplate);
        }
        if (source.Params != null) {
            this.Params = new AIGWMCPToolDBParam[source.Params.length];
            for (int i = 0; i < source.Params.length; i++) {
                this.Params[i] = new AIGWMCPToolDBParam(source.Params[i]);
            }
        }
        if (source.Database != null) {
            this.Database = new String(source.Database);
        }
        if (source.Table != null) {
            this.Table = new String(source.Table);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SqlTemplate", this.SqlTemplate);
        this.setParamArrayObj(map, prefix + "Params.", this.Params);
        this.setParamSimple(map, prefix + "Database", this.Database);
        this.setParamSimple(map, prefix + "Table", this.Table);

    }
}

