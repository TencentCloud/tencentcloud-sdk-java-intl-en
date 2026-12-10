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

public class SearchAssetRequest extends AbstractModel {

    /**
    * <p>Workspace ID</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>Maximum number of results. Default value: 30. Optional value range: 30–50.</p>
    */
    @SerializedName("MaxResults")
    @Expose
    private Long MaxResults;

    /**
    * <p>Keyword</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>List of asset types. For the types, see the response of ListEntityTypeMetas.</p>
    */
    @SerializedName("AssetTypes")
    @Expose
    private String [] AssetTypes;

    /**
    * <p>Pagination token. Set it to the NextPageToken returned on the previous page.</p>
    */
    @SerializedName("PageToken")
    @Expose
    private String PageToken;

    /**
    * <p>Search by asset owner.</p><ul><li>my: assets I own (when "my" is included, other uin values do not take effect)</li><li>uin: specified user uin</li></ul>
    */
    @SerializedName("Owner")
    @Expose
    private String [] Owner;

    /**
    * <p>Tag IDs</p>
    */
    @SerializedName("TagIds")
    @Expose
    private Long [] TagIds;

    /**
    * <p>Tag value IDs</p>
    */
    @SerializedName("TagValueIds")
    @Expose
    private Long [] TagValueIds;

    /**
    * <p>Update time, a 13-digit timestamp.</p>
    */
    @SerializedName("ModifiedTime")
    @Expose
    private String ModifiedTime;

    /**
    * <p>List of data catalogs</p>
    */
    @SerializedName("CatalogNames")
    @Expose
    private String [] CatalogNames;

    /**
    * <p>Workspace path filter (for non-catalog assets)</p>
    */
    @SerializedName("WorkspacePaths")
    @Expose
    private String [] WorkspacePaths;

    /**
    * <p>Whether to enable hybrid search.</p>
    */
    @SerializedName("EnableHybridSearch")
    @Expose
    private Boolean EnableHybridSearch;

    /**
    * <p>List of field tag IDs (optional). Use case: Search for assets (tables) by tags on fields, and return assets that contain the field tags. Difference from TagIds: TagIds filters by table-level tags, while FieldTagIds filters by field-level tags. Specification: An int64 array, with a maximum of 20 tag IDs for filtering at the same time.</p>
    */
    @SerializedName("FieldTagIds")
    @Expose
    private Long [] FieldTagIds;

    /**
    * <p>Sorting. If this parameter is empty, results are sorted by relevance in descending order by default.</p><p>Name:<br>PopularityQuantity: Popularity</p><p>Direction:<br>Desc: Descending order<br>Asc: Ascending order</p>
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
     * Get <p>Maximum number of results. Default value: 30. Optional value range: 30–50.</p> 
     * @return MaxResults <p>Maximum number of results. Default value: 30. Optional value range: 30–50.</p>
     */
    public Long getMaxResults() {
        return this.MaxResults;
    }

    /**
     * Set <p>Maximum number of results. Default value: 30. Optional value range: 30–50.</p>
     * @param MaxResults <p>Maximum number of results. Default value: 30. Optional value range: 30–50.</p>
     */
    public void setMaxResults(Long MaxResults) {
        this.MaxResults = MaxResults;
    }

    /**
     * Get <p>Keyword</p> 
     * @return Keyword <p>Keyword</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Keyword</p>
     * @param Keyword <p>Keyword</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>List of asset types. For the types, see the response of ListEntityTypeMetas.</p> 
     * @return AssetTypes <p>List of asset types. For the types, see the response of ListEntityTypeMetas.</p>
     */
    public String [] getAssetTypes() {
        return this.AssetTypes;
    }

    /**
     * Set <p>List of asset types. For the types, see the response of ListEntityTypeMetas.</p>
     * @param AssetTypes <p>List of asset types. For the types, see the response of ListEntityTypeMetas.</p>
     */
    public void setAssetTypes(String [] AssetTypes) {
        this.AssetTypes = AssetTypes;
    }

    /**
     * Get <p>Pagination token. Set it to the NextPageToken returned on the previous page.</p> 
     * @return PageToken <p>Pagination token. Set it to the NextPageToken returned on the previous page.</p>
     */
    public String getPageToken() {
        return this.PageToken;
    }

    /**
     * Set <p>Pagination token. Set it to the NextPageToken returned on the previous page.</p>
     * @param PageToken <p>Pagination token. Set it to the NextPageToken returned on the previous page.</p>
     */
    public void setPageToken(String PageToken) {
        this.PageToken = PageToken;
    }

    /**
     * Get <p>Search by asset owner.</p><ul><li>my: assets I own (when "my" is included, other uin values do not take effect)</li><li>uin: specified user uin</li></ul> 
     * @return Owner <p>Search by asset owner.</p><ul><li>my: assets I own (when "my" is included, other uin values do not take effect)</li><li>uin: specified user uin</li></ul>
     */
    public String [] getOwner() {
        return this.Owner;
    }

    /**
     * Set <p>Search by asset owner.</p><ul><li>my: assets I own (when "my" is included, other uin values do not take effect)</li><li>uin: specified user uin</li></ul>
     * @param Owner <p>Search by asset owner.</p><ul><li>my: assets I own (when "my" is included, other uin values do not take effect)</li><li>uin: specified user uin</li></ul>
     */
    public void setOwner(String [] Owner) {
        this.Owner = Owner;
    }

    /**
     * Get <p>Tag IDs</p> 
     * @return TagIds <p>Tag IDs</p>
     */
    public Long [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>Tag IDs</p>
     * @param TagIds <p>Tag IDs</p>
     */
    public void setTagIds(Long [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>Tag value IDs</p> 
     * @return TagValueIds <p>Tag value IDs</p>
     */
    public Long [] getTagValueIds() {
        return this.TagValueIds;
    }

    /**
     * Set <p>Tag value IDs</p>
     * @param TagValueIds <p>Tag value IDs</p>
     */
    public void setTagValueIds(Long [] TagValueIds) {
        this.TagValueIds = TagValueIds;
    }

    /**
     * Get <p>Update time, a 13-digit timestamp.</p> 
     * @return ModifiedTime <p>Update time, a 13-digit timestamp.</p>
     */
    public String getModifiedTime() {
        return this.ModifiedTime;
    }

    /**
     * Set <p>Update time, a 13-digit timestamp.</p>
     * @param ModifiedTime <p>Update time, a 13-digit timestamp.</p>
     */
    public void setModifiedTime(String ModifiedTime) {
        this.ModifiedTime = ModifiedTime;
    }

    /**
     * Get <p>List of data catalogs</p> 
     * @return CatalogNames <p>List of data catalogs</p>
     */
    public String [] getCatalogNames() {
        return this.CatalogNames;
    }

    /**
     * Set <p>List of data catalogs</p>
     * @param CatalogNames <p>List of data catalogs</p>
     */
    public void setCatalogNames(String [] CatalogNames) {
        this.CatalogNames = CatalogNames;
    }

    /**
     * Get <p>Workspace path filter (for non-catalog assets)</p> 
     * @return WorkspacePaths <p>Workspace path filter (for non-catalog assets)</p>
     */
    public String [] getWorkspacePaths() {
        return this.WorkspacePaths;
    }

    /**
     * Set <p>Workspace path filter (for non-catalog assets)</p>
     * @param WorkspacePaths <p>Workspace path filter (for non-catalog assets)</p>
     */
    public void setWorkspacePaths(String [] WorkspacePaths) {
        this.WorkspacePaths = WorkspacePaths;
    }

    /**
     * Get <p>Whether to enable hybrid search.</p> 
     * @return EnableHybridSearch <p>Whether to enable hybrid search.</p>
     */
    public Boolean getEnableHybridSearch() {
        return this.EnableHybridSearch;
    }

    /**
     * Set <p>Whether to enable hybrid search.</p>
     * @param EnableHybridSearch <p>Whether to enable hybrid search.</p>
     */
    public void setEnableHybridSearch(Boolean EnableHybridSearch) {
        this.EnableHybridSearch = EnableHybridSearch;
    }

    /**
     * Get <p>List of field tag IDs (optional). Use case: Search for assets (tables) by tags on fields, and return assets that contain the field tags. Difference from TagIds: TagIds filters by table-level tags, while FieldTagIds filters by field-level tags. Specification: An int64 array, with a maximum of 20 tag IDs for filtering at the same time.</p> 
     * @return FieldTagIds <p>List of field tag IDs (optional). Use case: Search for assets (tables) by tags on fields, and return assets that contain the field tags. Difference from TagIds: TagIds filters by table-level tags, while FieldTagIds filters by field-level tags. Specification: An int64 array, with a maximum of 20 tag IDs for filtering at the same time.</p>
     */
    public Long [] getFieldTagIds() {
        return this.FieldTagIds;
    }

    /**
     * Set <p>List of field tag IDs (optional). Use case: Search for assets (tables) by tags on fields, and return assets that contain the field tags. Difference from TagIds: TagIds filters by table-level tags, while FieldTagIds filters by field-level tags. Specification: An int64 array, with a maximum of 20 tag IDs for filtering at the same time.</p>
     * @param FieldTagIds <p>List of field tag IDs (optional). Use case: Search for assets (tables) by tags on fields, and return assets that contain the field tags. Difference from TagIds: TagIds filters by table-level tags, while FieldTagIds filters by field-level tags. Specification: An int64 array, with a maximum of 20 tag IDs for filtering at the same time.</p>
     */
    public void setFieldTagIds(Long [] FieldTagIds) {
        this.FieldTagIds = FieldTagIds;
    }

    /**
     * Get <p>Sorting. If this parameter is empty, results are sorted by relevance in descending order by default.</p><p>Name:<br>PopularityQuantity: Popularity</p><p>Direction:<br>Desc: Descending order<br>Asc: Ascending order</p> 
     * @return OrderBys <p>Sorting. If this parameter is empty, results are sorted by relevance in descending order by default.</p><p>Name:<br>PopularityQuantity: Popularity</p><p>Direction:<br>Desc: Descending order<br>Asc: Ascending order</p>
     */
    public OrderBy [] getOrderBys() {
        return this.OrderBys;
    }

    /**
     * Set <p>Sorting. If this parameter is empty, results are sorted by relevance in descending order by default.</p><p>Name:<br>PopularityQuantity: Popularity</p><p>Direction:<br>Desc: Descending order<br>Asc: Ascending order</p>
     * @param OrderBys <p>Sorting. If this parameter is empty, results are sorted by relevance in descending order by default.</p><p>Name:<br>PopularityQuantity: Popularity</p><p>Direction:<br>Desc: Descending order<br>Asc: Ascending order</p>
     */
    public void setOrderBys(OrderBy [] OrderBys) {
        this.OrderBys = OrderBys;
    }

    public SearchAssetRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchAssetRequest(SearchAssetRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.MaxResults != null) {
            this.MaxResults = new Long(source.MaxResults);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.AssetTypes != null) {
            this.AssetTypes = new String[source.AssetTypes.length];
            for (int i = 0; i < source.AssetTypes.length; i++) {
                this.AssetTypes[i] = new String(source.AssetTypes[i]);
            }
        }
        if (source.PageToken != null) {
            this.PageToken = new String(source.PageToken);
        }
        if (source.Owner != null) {
            this.Owner = new String[source.Owner.length];
            for (int i = 0; i < source.Owner.length; i++) {
                this.Owner[i] = new String(source.Owner[i]);
            }
        }
        if (source.TagIds != null) {
            this.TagIds = new Long[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new Long(source.TagIds[i]);
            }
        }
        if (source.TagValueIds != null) {
            this.TagValueIds = new Long[source.TagValueIds.length];
            for (int i = 0; i < source.TagValueIds.length; i++) {
                this.TagValueIds[i] = new Long(source.TagValueIds[i]);
            }
        }
        if (source.ModifiedTime != null) {
            this.ModifiedTime = new String(source.ModifiedTime);
        }
        if (source.CatalogNames != null) {
            this.CatalogNames = new String[source.CatalogNames.length];
            for (int i = 0; i < source.CatalogNames.length; i++) {
                this.CatalogNames[i] = new String(source.CatalogNames[i]);
            }
        }
        if (source.WorkspacePaths != null) {
            this.WorkspacePaths = new String[source.WorkspacePaths.length];
            for (int i = 0; i < source.WorkspacePaths.length; i++) {
                this.WorkspacePaths[i] = new String(source.WorkspacePaths[i]);
            }
        }
        if (source.EnableHybridSearch != null) {
            this.EnableHybridSearch = new Boolean(source.EnableHybridSearch);
        }
        if (source.FieldTagIds != null) {
            this.FieldTagIds = new Long[source.FieldTagIds.length];
            for (int i = 0; i < source.FieldTagIds.length; i++) {
                this.FieldTagIds[i] = new Long(source.FieldTagIds[i]);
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
        this.setParamSimple(map, prefix + "MaxResults", this.MaxResults);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamArraySimple(map, prefix + "AssetTypes.", this.AssetTypes);
        this.setParamSimple(map, prefix + "PageToken", this.PageToken);
        this.setParamArraySimple(map, prefix + "Owner.", this.Owner);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArraySimple(map, prefix + "TagValueIds.", this.TagValueIds);
        this.setParamSimple(map, prefix + "ModifiedTime", this.ModifiedTime);
        this.setParamArraySimple(map, prefix + "CatalogNames.", this.CatalogNames);
        this.setParamArraySimple(map, prefix + "WorkspacePaths.", this.WorkspacePaths);
        this.setParamSimple(map, prefix + "EnableHybridSearch", this.EnableHybridSearch);
        this.setParamArraySimple(map, prefix + "FieldTagIds.", this.FieldTagIds);
        this.setParamArrayObj(map, prefix + "OrderBys.", this.OrderBys);

    }
}

