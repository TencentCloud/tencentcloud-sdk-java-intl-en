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

public class ListSemanticModelsRequest extends AbstractModel {

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of model IDs. You can get the model IDs through the ListSemanticModels API.</p>
    */
    @SerializedName("IdList")
    @Expose
    private String [] IdList;

    /**
    * <p>[Deprecated. Use Keyword instead.] Retained for compatibility with existing callers. If both this parameter and Keyword are passed in, Keyword takes precedence.</p><p>Keyword</p>
    */
    @SerializedName("KeyWord")
    @Expose
    private String KeyWord;

    /**
    * <p>Keyword</p><p>Standard spelling, which replaces KeyWord. If both this field and KeyWord are passed in, this field takes precedence.</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>List of owners</p>
    */
    @SerializedName("OwnerList")
    @Expose
    private String [] OwnerList;

    /**
    * <p>List of updaters</p>
    */
    @SerializedName("UpdateUserList")
    @Expose
    private String [] UpdateUserList;

    /**
    * <p>Update start time</p>
    */
    @SerializedName("StartUpdateTime")
    @Expose
    private String StartUpdateTime;

    /**
    * <p>Update end time</p>
    */
    @SerializedName("EndUpdateTime")
    @Expose
    private String EndUpdateTime;

    /**
    * <p>List of metadata statuses</p>
    */
    @SerializedName("MetadataStatusList")
    @Expose
    private Long [] MetadataStatusList;

    /**
    * <p>Sorting method.</p>
    */
    @SerializedName("OrderByUpdateTime")
    @Expose
    private String OrderByUpdateTime;

    /**
    * <p>Page number</p><p>Page number, starting from 1.</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Page size</p><p>Number of entries returned per page. Value range: [10, 200]. Default value: 10.</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Filter by data source ID, associated with t_source.datasource_id (not passed in = not filtered). You can obtain it through the ListConnections API.</p>
    */
    @SerializedName("DatasourceId")
    @Expose
    private String DatasourceId;

    /**
    * <p>Filters semantic models that are not associated with any data source (takes effect when DatasourceId is empty and FilterNullDatasource is true).</p>
    */
    @SerializedName("FilterNullDatasource")
    @Expose
    private Boolean FilterNullDatasource;

    /**
    * <p>Filter by catalog source. Optional. Valid values: METALAKE / SETATS (invalid values will cause InvalidParameterValue). Filters by the table_type of the semantic model's main table (main_source_id corresponds to a row in t_source), consistent with the normalization rules of SemanticModelVO.CatalogSource: SETATS only matches models whose main table is not directly connected and whose table_type = 'SETATS'; METALAKE matches models whose main table is not directly connected and whose table_type is not 'SETATS' (including existing empty or dirty table_type as a fallback). Models with a directly connected main table / without a main table (including those whose main table is a logical view) do not match any CatalogSource filter value. Not passing this parameter or passing an empty string means no filtering is applied.</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * <p>Filters only semantic models that are not associated with any business domain. Default value: false. The model tags do not match any active business domain tags. When set to true, DomainIdList is ignored (the two are mutually exclusive).</p>
    */
    @SerializedName("OrphanOnly")
    @Expose
    private Boolean OrphanOnly;

    /**
    * <p>List of business domain IDs, used to filter by business domain. After being passed in, the system uses the tags associated with the business domains to look up the matching set of semantic model IDs, and then queries the union of this set and the input IdList. Business domain IDs can be obtained through the ListOntologyDomains API of the wedata cloud API.</p>
    */
    @SerializedName("DomainIdList")
    @Expose
    private Long [] DomainIdList;

    /**
    * <p>List of multi-field sorting parameters. The order of the array indicates the sorting priority. The same Name cannot be repeated. Currently, Name only supports UpdateTime - sorting by update time. Valid values for Direction: Asc - ascending order, Desc - descending order. If both OrderBys and OrderByUpdateTime are passed in, OrderBys takes precedence.</p>
    */
    @SerializedName("OrderBys")
    @Expose
    private OrderBy [] OrderBys;

    /**
     * Get <p>Workspace ID</p> 
     * @return WorkspaceId <p>Workspace ID</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID</p>
     * @param WorkspaceId <p>Workspace ID</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>List of model IDs. You can get the model IDs through the ListSemanticModels API.</p> 
     * @return IdList <p>List of model IDs. You can get the model IDs through the ListSemanticModels API.</p>
     */
    public String [] getIdList() {
        return this.IdList;
    }

    /**
     * Set <p>List of model IDs. You can get the model IDs through the ListSemanticModels API.</p>
     * @param IdList <p>List of model IDs. You can get the model IDs through the ListSemanticModels API.</p>
     */
    public void setIdList(String [] IdList) {
        this.IdList = IdList;
    }

    /**
     * Get <p>[Deprecated. Use Keyword instead.] Retained for compatibility with existing callers. If both this parameter and Keyword are passed in, Keyword takes precedence.</p><p>Keyword</p> 
     * @return KeyWord <p>[Deprecated. Use Keyword instead.] Retained for compatibility with existing callers. If both this parameter and Keyword are passed in, Keyword takes precedence.</p><p>Keyword</p>
     */
    public String getKeyWord() {
        return this.KeyWord;
    }

    /**
     * Set <p>[Deprecated. Use Keyword instead.] Retained for compatibility with existing callers. If both this parameter and Keyword are passed in, Keyword takes precedence.</p><p>Keyword</p>
     * @param KeyWord <p>[Deprecated. Use Keyword instead.] Retained for compatibility with existing callers. If both this parameter and Keyword are passed in, Keyword takes precedence.</p><p>Keyword</p>
     */
    public void setKeyWord(String KeyWord) {
        this.KeyWord = KeyWord;
    }

    /**
     * Get <p>Keyword</p><p>Standard spelling, which replaces KeyWord. If both this field and KeyWord are passed in, this field takes precedence.</p> 
     * @return Keyword <p>Keyword</p><p>Standard spelling, which replaces KeyWord. If both this field and KeyWord are passed in, this field takes precedence.</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Keyword</p><p>Standard spelling, which replaces KeyWord. If both this field and KeyWord are passed in, this field takes precedence.</p>
     * @param Keyword <p>Keyword</p><p>Standard spelling, which replaces KeyWord. If both this field and KeyWord are passed in, this field takes precedence.</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>List of owners</p> 
     * @return OwnerList <p>List of owners</p>
     */
    public String [] getOwnerList() {
        return this.OwnerList;
    }

    /**
     * Set <p>List of owners</p>
     * @param OwnerList <p>List of owners</p>
     */
    public void setOwnerList(String [] OwnerList) {
        this.OwnerList = OwnerList;
    }

    /**
     * Get <p>List of updaters</p> 
     * @return UpdateUserList <p>List of updaters</p>
     */
    public String [] getUpdateUserList() {
        return this.UpdateUserList;
    }

    /**
     * Set <p>List of updaters</p>
     * @param UpdateUserList <p>List of updaters</p>
     */
    public void setUpdateUserList(String [] UpdateUserList) {
        this.UpdateUserList = UpdateUserList;
    }

    /**
     * Get <p>Update start time</p> 
     * @return StartUpdateTime <p>Update start time</p>
     */
    public String getStartUpdateTime() {
        return this.StartUpdateTime;
    }

    /**
     * Set <p>Update start time</p>
     * @param StartUpdateTime <p>Update start time</p>
     */
    public void setStartUpdateTime(String StartUpdateTime) {
        this.StartUpdateTime = StartUpdateTime;
    }

    /**
     * Get <p>Update end time</p> 
     * @return EndUpdateTime <p>Update end time</p>
     */
    public String getEndUpdateTime() {
        return this.EndUpdateTime;
    }

    /**
     * Set <p>Update end time</p>
     * @param EndUpdateTime <p>Update end time</p>
     */
    public void setEndUpdateTime(String EndUpdateTime) {
        this.EndUpdateTime = EndUpdateTime;
    }

    /**
     * Get <p>List of metadata statuses</p> 
     * @return MetadataStatusList <p>List of metadata statuses</p>
     */
    public Long [] getMetadataStatusList() {
        return this.MetadataStatusList;
    }

    /**
     * Set <p>List of metadata statuses</p>
     * @param MetadataStatusList <p>List of metadata statuses</p>
     */
    public void setMetadataStatusList(Long [] MetadataStatusList) {
        this.MetadataStatusList = MetadataStatusList;
    }

    /**
     * Get <p>Sorting method.</p> 
     * @return OrderByUpdateTime <p>Sorting method.</p>
     */
    public String getOrderByUpdateTime() {
        return this.OrderByUpdateTime;
    }

    /**
     * Set <p>Sorting method.</p>
     * @param OrderByUpdateTime <p>Sorting method.</p>
     */
    public void setOrderByUpdateTime(String OrderByUpdateTime) {
        this.OrderByUpdateTime = OrderByUpdateTime;
    }

    /**
     * Get <p>Page number</p><p>Page number, starting from 1.</p> 
     * @return PageNumber <p>Page number</p><p>Page number, starting from 1.</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number</p><p>Page number, starting from 1.</p>
     * @param PageNumber <p>Page number</p><p>Page number, starting from 1.</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Page size</p><p>Number of entries returned per page. Value range: [10, 200]. Default value: 10.</p> 
     * @return PageSize <p>Page size</p><p>Number of entries returned per page. Value range: [10, 200]. Default value: 10.</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Page size</p><p>Number of entries returned per page. Value range: [10, 200]. Default value: 10.</p>
     * @param PageSize <p>Page size</p><p>Number of entries returned per page. Value range: [10, 200]. Default value: 10.</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Filter by data source ID, associated with t_source.datasource_id (not passed in = not filtered). You can obtain it through the ListConnections API.</p> 
     * @return DatasourceId <p>Filter by data source ID, associated with t_source.datasource_id (not passed in = not filtered). You can obtain it through the ListConnections API.</p>
     */
    public String getDatasourceId() {
        return this.DatasourceId;
    }

    /**
     * Set <p>Filter by data source ID, associated with t_source.datasource_id (not passed in = not filtered). You can obtain it through the ListConnections API.</p>
     * @param DatasourceId <p>Filter by data source ID, associated with t_source.datasource_id (not passed in = not filtered). You can obtain it through the ListConnections API.</p>
     */
    public void setDatasourceId(String DatasourceId) {
        this.DatasourceId = DatasourceId;
    }

    /**
     * Get <p>Filters semantic models that are not associated with any data source (takes effect when DatasourceId is empty and FilterNullDatasource is true).</p> 
     * @return FilterNullDatasource <p>Filters semantic models that are not associated with any data source (takes effect when DatasourceId is empty and FilterNullDatasource is true).</p>
     */
    public Boolean getFilterNullDatasource() {
        return this.FilterNullDatasource;
    }

    /**
     * Set <p>Filters semantic models that are not associated with any data source (takes effect when DatasourceId is empty and FilterNullDatasource is true).</p>
     * @param FilterNullDatasource <p>Filters semantic models that are not associated with any data source (takes effect when DatasourceId is empty and FilterNullDatasource is true).</p>
     */
    public void setFilterNullDatasource(Boolean FilterNullDatasource) {
        this.FilterNullDatasource = FilterNullDatasource;
    }

    /**
     * Get <p>Filter by catalog source. Optional. Valid values: METALAKE / SETATS (invalid values will cause InvalidParameterValue). Filters by the table_type of the semantic model's main table (main_source_id corresponds to a row in t_source), consistent with the normalization rules of SemanticModelVO.CatalogSource: SETATS only matches models whose main table is not directly connected and whose table_type = 'SETATS'; METALAKE matches models whose main table is not directly connected and whose table_type is not 'SETATS' (including existing empty or dirty table_type as a fallback). Models with a directly connected main table / without a main table (including those whose main table is a logical view) do not match any CatalogSource filter value. Not passing this parameter or passing an empty string means no filtering is applied.</p> 
     * @return CatalogSource <p>Filter by catalog source. Optional. Valid values: METALAKE / SETATS (invalid values will cause InvalidParameterValue). Filters by the table_type of the semantic model's main table (main_source_id corresponds to a row in t_source), consistent with the normalization rules of SemanticModelVO.CatalogSource: SETATS only matches models whose main table is not directly connected and whose table_type = 'SETATS'; METALAKE matches models whose main table is not directly connected and whose table_type is not 'SETATS' (including existing empty or dirty table_type as a fallback). Models with a directly connected main table / without a main table (including those whose main table is a logical view) do not match any CatalogSource filter value. Not passing this parameter or passing an empty string means no filtering is applied.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Filter by catalog source. Optional. Valid values: METALAKE / SETATS (invalid values will cause InvalidParameterValue). Filters by the table_type of the semantic model's main table (main_source_id corresponds to a row in t_source), consistent with the normalization rules of SemanticModelVO.CatalogSource: SETATS only matches models whose main table is not directly connected and whose table_type = 'SETATS'; METALAKE matches models whose main table is not directly connected and whose table_type is not 'SETATS' (including existing empty or dirty table_type as a fallback). Models with a directly connected main table / without a main table (including those whose main table is a logical view) do not match any CatalogSource filter value. Not passing this parameter or passing an empty string means no filtering is applied.</p>
     * @param CatalogSource <p>Filter by catalog source. Optional. Valid values: METALAKE / SETATS (invalid values will cause InvalidParameterValue). Filters by the table_type of the semantic model's main table (main_source_id corresponds to a row in t_source), consistent with the normalization rules of SemanticModelVO.CatalogSource: SETATS only matches models whose main table is not directly connected and whose table_type = 'SETATS'; METALAKE matches models whose main table is not directly connected and whose table_type is not 'SETATS' (including existing empty or dirty table_type as a fallback). Models with a directly connected main table / without a main table (including those whose main table is a logical view) do not match any CatalogSource filter value. Not passing this parameter or passing an empty string means no filtering is applied.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get <p>Filters only semantic models that are not associated with any business domain. Default value: false. The model tags do not match any active business domain tags. When set to true, DomainIdList is ignored (the two are mutually exclusive).</p> 
     * @return OrphanOnly <p>Filters only semantic models that are not associated with any business domain. Default value: false. The model tags do not match any active business domain tags. When set to true, DomainIdList is ignored (the two are mutually exclusive).</p>
     */
    public Boolean getOrphanOnly() {
        return this.OrphanOnly;
    }

    /**
     * Set <p>Filters only semantic models that are not associated with any business domain. Default value: false. The model tags do not match any active business domain tags. When set to true, DomainIdList is ignored (the two are mutually exclusive).</p>
     * @param OrphanOnly <p>Filters only semantic models that are not associated with any business domain. Default value: false. The model tags do not match any active business domain tags. When set to true, DomainIdList is ignored (the two are mutually exclusive).</p>
     */
    public void setOrphanOnly(Boolean OrphanOnly) {
        this.OrphanOnly = OrphanOnly;
    }

    /**
     * Get <p>List of business domain IDs, used to filter by business domain. After being passed in, the system uses the tags associated with the business domains to look up the matching set of semantic model IDs, and then queries the union of this set and the input IdList. Business domain IDs can be obtained through the ListOntologyDomains API of the wedata cloud API.</p> 
     * @return DomainIdList <p>List of business domain IDs, used to filter by business domain. After being passed in, the system uses the tags associated with the business domains to look up the matching set of semantic model IDs, and then queries the union of this set and the input IdList. Business domain IDs can be obtained through the ListOntologyDomains API of the wedata cloud API.</p>
     */
    public Long [] getDomainIdList() {
        return this.DomainIdList;
    }

    /**
     * Set <p>List of business domain IDs, used to filter by business domain. After being passed in, the system uses the tags associated with the business domains to look up the matching set of semantic model IDs, and then queries the union of this set and the input IdList. Business domain IDs can be obtained through the ListOntologyDomains API of the wedata cloud API.</p>
     * @param DomainIdList <p>List of business domain IDs, used to filter by business domain. After being passed in, the system uses the tags associated with the business domains to look up the matching set of semantic model IDs, and then queries the union of this set and the input IdList. Business domain IDs can be obtained through the ListOntologyDomains API of the wedata cloud API.</p>
     */
    public void setDomainIdList(Long [] DomainIdList) {
        this.DomainIdList = DomainIdList;
    }

    /**
     * Get <p>List of multi-field sorting parameters. The order of the array indicates the sorting priority. The same Name cannot be repeated. Currently, Name only supports UpdateTime - sorting by update time. Valid values for Direction: Asc - ascending order, Desc - descending order. If both OrderBys and OrderByUpdateTime are passed in, OrderBys takes precedence.</p> 
     * @return OrderBys <p>List of multi-field sorting parameters. The order of the array indicates the sorting priority. The same Name cannot be repeated. Currently, Name only supports UpdateTime - sorting by update time. Valid values for Direction: Asc - ascending order, Desc - descending order. If both OrderBys and OrderByUpdateTime are passed in, OrderBys takes precedence.</p>
     */
    public OrderBy [] getOrderBys() {
        return this.OrderBys;
    }

    /**
     * Set <p>List of multi-field sorting parameters. The order of the array indicates the sorting priority. The same Name cannot be repeated. Currently, Name only supports UpdateTime - sorting by update time. Valid values for Direction: Asc - ascending order, Desc - descending order. If both OrderBys and OrderByUpdateTime are passed in, OrderBys takes precedence.</p>
     * @param OrderBys <p>List of multi-field sorting parameters. The order of the array indicates the sorting priority. The same Name cannot be repeated. Currently, Name only supports UpdateTime - sorting by update time. Valid values for Direction: Asc - ascending order, Desc - descending order. If both OrderBys and OrderByUpdateTime are passed in, OrderBys takes precedence.</p>
     */
    public void setOrderBys(OrderBy [] OrderBys) {
        this.OrderBys = OrderBys;
    }

    public ListSemanticModelsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListSemanticModelsRequest(ListSemanticModelsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.IdList != null) {
            this.IdList = new String[source.IdList.length];
            for (int i = 0; i < source.IdList.length; i++) {
                this.IdList[i] = new String(source.IdList[i]);
            }
        }
        if (source.KeyWord != null) {
            this.KeyWord = new String(source.KeyWord);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.OwnerList != null) {
            this.OwnerList = new String[source.OwnerList.length];
            for (int i = 0; i < source.OwnerList.length; i++) {
                this.OwnerList[i] = new String(source.OwnerList[i]);
            }
        }
        if (source.UpdateUserList != null) {
            this.UpdateUserList = new String[source.UpdateUserList.length];
            for (int i = 0; i < source.UpdateUserList.length; i++) {
                this.UpdateUserList[i] = new String(source.UpdateUserList[i]);
            }
        }
        if (source.StartUpdateTime != null) {
            this.StartUpdateTime = new String(source.StartUpdateTime);
        }
        if (source.EndUpdateTime != null) {
            this.EndUpdateTime = new String(source.EndUpdateTime);
        }
        if (source.MetadataStatusList != null) {
            this.MetadataStatusList = new Long[source.MetadataStatusList.length];
            for (int i = 0; i < source.MetadataStatusList.length; i++) {
                this.MetadataStatusList[i] = new Long(source.MetadataStatusList[i]);
            }
        }
        if (source.OrderByUpdateTime != null) {
            this.OrderByUpdateTime = new String(source.OrderByUpdateTime);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.DatasourceId != null) {
            this.DatasourceId = new String(source.DatasourceId);
        }
        if (source.FilterNullDatasource != null) {
            this.FilterNullDatasource = new Boolean(source.FilterNullDatasource);
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.OrphanOnly != null) {
            this.OrphanOnly = new Boolean(source.OrphanOnly);
        }
        if (source.DomainIdList != null) {
            this.DomainIdList = new Long[source.DomainIdList.length];
            for (int i = 0; i < source.DomainIdList.length; i++) {
                this.DomainIdList[i] = new Long(source.DomainIdList[i]);
            }
        }
        if (source.OrderBys != null) {
            this.OrderBys = new OrderBy[source.OrderBys.length];
            for (int i = 0; i < source.OrderBys.length; i++) {
                this.OrderBys[i] = new OrderBy(source.OrderBys[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "IdList.", this.IdList);
        this.setParamSimple(map, prefix + "KeyWord", this.KeyWord);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArraySimple(map, prefix + "OwnerList.", this.OwnerList);
        this.setParamArraySimple(map, prefix + "UpdateUserList.", this.UpdateUserList);
        this.setParamSimple(map, prefix + "StartUpdateTime", this.StartUpdateTime);
        this.setParamSimple(map, prefix + "EndUpdateTime", this.EndUpdateTime);
        this.setParamArraySimple(map, prefix + "MetadataStatusList.", this.MetadataStatusList);
        this.setParamSimple(map, prefix + "OrderByUpdateTime", this.OrderByUpdateTime);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "DatasourceId", this.DatasourceId);
        this.setParamSimple(map, prefix + "FilterNullDatasource", this.FilterNullDatasource);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "OrphanOnly", this.OrphanOnly);
        this.setParamArraySimple(map, prefix + "DomainIdList.", this.DomainIdList);
        this.setParamArrayObj(map, prefix + "OrderBys.", this.OrderBys);

    }
}

