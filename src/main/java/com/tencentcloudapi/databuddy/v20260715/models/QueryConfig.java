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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QueryConfig extends AbstractModel {

    /**
    * <p>Advanced SQL script configuration, base64</p>
    */
    @SerializedName("AdvanceConfig")
    @Expose
    private String AdvanceConfig;

    /**
    * <p>Default catalog of the SQL script</p>
    */
    @SerializedName("DefaultCatalog")
    @Expose
    private String DefaultCatalog;

    /**
    * <p>Default schema of the SQL script</p>
    */
    @SerializedName("DefaultSchema")
    @Expose
    private String DefaultSchema;

    /**
    * <p>Additional parameters of the SQL script, json string</p>
    */
    @SerializedName("ExtraParams")
    @Expose
    private String ExtraParams;

    /**
    * <p>SQL script parameter information, json string</p>
    */
    @SerializedName("Params")
    @Expose
    private String Params;

    /**
    * <p>ID of the resource group bound to the SQL script</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>SQL script syntax tag</p>
    */
    @SerializedName("SqlSyntax")
    @Expose
    private String SqlSyntax;

    /**
    * <p>Platform cluster id</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>Source type of the default Catalog, used to distinguish which Catalog system the default Catalog belongs to. Optional. Maximum length: 32. Valid values: METALAKE - TC Catalog (metadata lake Catalog); SETATS - Setats Catalog. If the value is empty/invalid, the backend falls back to METALAKE.</p>
    */
    @SerializedName("DefaultCatalogSource")
    @Expose
    private String DefaultCatalogSource;

    /**
     * Get <p>Advanced SQL script configuration, base64</p> 
     * @return AdvanceConfig <p>Advanced SQL script configuration, base64</p>
     */
    public String getAdvanceConfig() {
        return this.AdvanceConfig;
    }

    /**
     * Set <p>Advanced SQL script configuration, base64</p>
     * @param AdvanceConfig <p>Advanced SQL script configuration, base64</p>
     */
    public void setAdvanceConfig(String AdvanceConfig) {
        this.AdvanceConfig = AdvanceConfig;
    }

    /**
     * Get <p>Default catalog of the SQL script</p> 
     * @return DefaultCatalog <p>Default catalog of the SQL script</p>
     */
    public String getDefaultCatalog() {
        return this.DefaultCatalog;
    }

    /**
     * Set <p>Default catalog of the SQL script</p>
     * @param DefaultCatalog <p>Default catalog of the SQL script</p>
     */
    public void setDefaultCatalog(String DefaultCatalog) {
        this.DefaultCatalog = DefaultCatalog;
    }

    /**
     * Get <p>Default schema of the SQL script</p> 
     * @return DefaultSchema <p>Default schema of the SQL script</p>
     */
    public String getDefaultSchema() {
        return this.DefaultSchema;
    }

    /**
     * Set <p>Default schema of the SQL script</p>
     * @param DefaultSchema <p>Default schema of the SQL script</p>
     */
    public void setDefaultSchema(String DefaultSchema) {
        this.DefaultSchema = DefaultSchema;
    }

    /**
     * Get <p>Additional parameters of the SQL script, json string</p> 
     * @return ExtraParams <p>Additional parameters of the SQL script, json string</p>
     */
    public String getExtraParams() {
        return this.ExtraParams;
    }

    /**
     * Set <p>Additional parameters of the SQL script, json string</p>
     * @param ExtraParams <p>Additional parameters of the SQL script, json string</p>
     */
    public void setExtraParams(String ExtraParams) {
        this.ExtraParams = ExtraParams;
    }

    /**
     * Get <p>SQL script parameter information, json string</p> 
     * @return Params <p>SQL script parameter information, json string</p>
     */
    public String getParams() {
        return this.Params;
    }

    /**
     * Set <p>SQL script parameter information, json string</p>
     * @param Params <p>SQL script parameter information, json string</p>
     */
    public void setParams(String Params) {
        this.Params = Params;
    }

    /**
     * Get <p>ID of the resource group bound to the SQL script</p> 
     * @return ResourceId <p>ID of the resource group bound to the SQL script</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>ID of the resource group bound to the SQL script</p>
     * @param ResourceId <p>ID of the resource group bound to the SQL script</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>SQL script syntax tag</p> 
     * @return SqlSyntax <p>SQL script syntax tag</p>
     */
    public String getSqlSyntax() {
        return this.SqlSyntax;
    }

    /**
     * Set <p>SQL script syntax tag</p>
     * @param SqlSyntax <p>SQL script syntax tag</p>
     */
    public void setSqlSyntax(String SqlSyntax) {
        this.SqlSyntax = SqlSyntax;
    }

    /**
     * Get <p>Platform cluster id</p> 
     * @return ClusterId <p>Platform cluster id</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>Platform cluster id</p>
     * @param ClusterId <p>Platform cluster id</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>Source type of the default Catalog, used to distinguish which Catalog system the default Catalog belongs to. Optional. Maximum length: 32. Valid values: METALAKE - TC Catalog (metadata lake Catalog); SETATS - Setats Catalog. If the value is empty/invalid, the backend falls back to METALAKE.</p> 
     * @return DefaultCatalogSource <p>Source type of the default Catalog, used to distinguish which Catalog system the default Catalog belongs to. Optional. Maximum length: 32. Valid values: METALAKE - TC Catalog (metadata lake Catalog); SETATS - Setats Catalog. If the value is empty/invalid, the backend falls back to METALAKE.</p>
     */
    public String getDefaultCatalogSource() {
        return this.DefaultCatalogSource;
    }

    /**
     * Set <p>Source type of the default Catalog, used to distinguish which Catalog system the default Catalog belongs to. Optional. Maximum length: 32. Valid values: METALAKE - TC Catalog (metadata lake Catalog); SETATS - Setats Catalog. If the value is empty/invalid, the backend falls back to METALAKE.</p>
     * @param DefaultCatalogSource <p>Source type of the default Catalog, used to distinguish which Catalog system the default Catalog belongs to. Optional. Maximum length: 32. Valid values: METALAKE - TC Catalog (metadata lake Catalog); SETATS - Setats Catalog. If the value is empty/invalid, the backend falls back to METALAKE.</p>
     */
    public void setDefaultCatalogSource(String DefaultCatalogSource) {
        this.DefaultCatalogSource = DefaultCatalogSource;
    }

    public QueryConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryConfig(QueryConfig source) {
        if (source.AdvanceConfig != null) {
            this.AdvanceConfig = new String(source.AdvanceConfig);
        }
        if (source.DefaultCatalog != null) {
            this.DefaultCatalog = new String(source.DefaultCatalog);
        }
        if (source.DefaultSchema != null) {
            this.DefaultSchema = new String(source.DefaultSchema);
        }
        if (source.ExtraParams != null) {
            this.ExtraParams = new String(source.ExtraParams);
        }
        if (source.Params != null) {
            this.Params = new String(source.Params);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.SqlSyntax != null) {
            this.SqlSyntax = new String(source.SqlSyntax);
        }
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.DefaultCatalogSource != null) {
            this.DefaultCatalogSource = new String(source.DefaultCatalogSource);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AdvanceConfig", this.AdvanceConfig);
        this.setParamSimple(map, prefix + "DefaultCatalog", this.DefaultCatalog);
        this.setParamSimple(map, prefix + "DefaultSchema", this.DefaultSchema);
        this.setParamSimple(map, prefix + "ExtraParams", this.ExtraParams);
        this.setParamSimple(map, prefix + "Params", this.Params);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "SqlSyntax", this.SqlSyntax);
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "DefaultCatalogSource", this.DefaultCatalogSource);

    }
}

