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

public class ListTagsRequest extends AbstractModel {

    /**
    * <p>Workspace ID (required)</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * <p>List of tag IDs (optional, exact filter, pass multiple IDs in an array)<br>Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags</p>
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * <p>List of tag names (optional, exact query, pass multiple names in an array; KeyWord takes precedence)</p>
    */
    @SerializedName("TagNames")
    @Expose
    private String [] TagNames;

    /**
    * <p>Management status filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: UNCONTROLLED: Unmanaged</li><li>2: SYSTEM_CONTROLLED: System-defined and managed</li><li>3: CUSTOMER_CONTROLLED: User-defined and managed</li></ul>
    */
    @SerializedName("Control")
    @Expose
    private Long Control;

    /**
    * <p>List of tag types (optional, multiple selection, types 1 and 2 are queried by default if not passed)</p><p>Enum values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul>
    */
    @SerializedName("Types")
    @Expose
    private Long [] Types;

    /**
    * <p>Deprecated. Use Keyword instead. Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
    */
    @SerializedName("KeyWord")
    @Expose
    private String KeyWord;

    /**
    * <p>List of sorting methods (optional). By default, sorted by ID in descending order. Each item is in the format of "FieldName Direction"</p><p>Supported fields:</p><ul><li>CreateTime: Creation time</li><li>Id: Tag ID</li></ul><p>Supported directions: asc (ascending) and desc (descending), case-insensitive</p><p>⚠️ A parameter error is returned if the field name or direction is invalid</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String [] OrderBy;

    /**
    * <p>Source type filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: System tag (injected during system initialization)</li><li>2: Custom tag (created by users)</li></ul>
    */
    @SerializedName("SourceTypes")
    @Expose
    private Long [] SourceTypes;

    /**
    * <p>Security compliance filter (optional, only valid for Type=4 desensitization tags, no filtering if not passed, case-sensitive)</p><p>Enum values:</p><ul><li>PII: Personally identifiable information</li><li>GDPR: EU General Data Protection Regulation</li><li>HIPAA: U.S. Health Insurance Portability and Accountability Act</li><li>PCI-DSS: Payment Card Industry Data Security Standard</li><li>CCPA: California Consumer Privacy Act</li><li>PDPA: Personal Data Protection Act</li></ul>
    */
    @SerializedName("SecurityTypes")
    @Expose
    private String [] SecurityTypes;

    /**
    * <p>Policy association status filter (optional, only valid for Type=4 desensitization tags)</p><p>Enum values:</p><ul><li>0: No filtering (default)</li><li>1: Associated with a desensitization policy</li><li>2: Not associated with a desensitization policy</li></ul>
    */
    @SerializedName("PolicyBindStatus")
    @Expose
    private Long PolicyBindStatus;

    /**
    * <p>Whether to query tenant-shared tags (optional): true - tags shared across workspaces, false - tags in the current workspace</p>
    */
    @SerializedName("Shared")
    @Expose
    private Boolean Shared;

    /**
    * <p>Page number (optional), starting from 1. Default value: 1</p>
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * <p>Number of returned items per page (optional). Default value: 10. Minimum value: 10. Maximum value: 200</p>
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * <p>Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
     * Get <p>Workspace ID (required)</p> 
     * @return WorkspaceId <p>Workspace ID (required)</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>Workspace ID (required)</p>
     * @param WorkspaceId <p>Workspace ID (required)</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get <p>List of tag IDs (optional, exact filter, pass multiple IDs in an array)<br>Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags</p> 
     * @return TagIds <p>List of tag IDs (optional, exact filter, pass multiple IDs in an array)<br>Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags</p>
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set <p>List of tag IDs (optional, exact filter, pass multiple IDs in an array)<br>Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags</p>
     * @param TagIds <p>List of tag IDs (optional, exact filter, pass multiple IDs in an array)<br>Source: Items[].TagId returned by ListTags or TagIds[] returned by CreateTags</p>
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get <p>List of tag names (optional, exact query, pass multiple names in an array; KeyWord takes precedence)</p> 
     * @return TagNames <p>List of tag names (optional, exact query, pass multiple names in an array; KeyWord takes precedence)</p>
     */
    public String [] getTagNames() {
        return this.TagNames;
    }

    /**
     * Set <p>List of tag names (optional, exact query, pass multiple names in an array; KeyWord takes precedence)</p>
     * @param TagNames <p>List of tag names (optional, exact query, pass multiple names in an array; KeyWord takes precedence)</p>
     */
    public void setTagNames(String [] TagNames) {
        this.TagNames = TagNames;
    }

    /**
     * Get <p>Management status filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: UNCONTROLLED: Unmanaged</li><li>2: SYSTEM_CONTROLLED: System-defined and managed</li><li>3: CUSTOMER_CONTROLLED: User-defined and managed</li></ul> 
     * @return Control <p>Management status filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: UNCONTROLLED: Unmanaged</li><li>2: SYSTEM_CONTROLLED: System-defined and managed</li><li>3: CUSTOMER_CONTROLLED: User-defined and managed</li></ul>
     */
    public Long getControl() {
        return this.Control;
    }

    /**
     * Set <p>Management status filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: UNCONTROLLED: Unmanaged</li><li>2: SYSTEM_CONTROLLED: System-defined and managed</li><li>3: CUSTOMER_CONTROLLED: User-defined and managed</li></ul>
     * @param Control <p>Management status filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: UNCONTROLLED: Unmanaged</li><li>2: SYSTEM_CONTROLLED: System-defined and managed</li><li>3: CUSTOMER_CONTROLLED: User-defined and managed</li></ul>
     */
    public void setControl(Long Control) {
        this.Control = Control;
    }

    /**
     * Get <p>List of tag types (optional, multiple selection, types 1 and 2 are queried by default if not passed)</p><p>Enum values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul> 
     * @return Types <p>List of tag types (optional, multiple selection, types 1 and 2 are queried by default if not passed)</p><p>Enum values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul>
     */
    public Long [] getTypes() {
        return this.Types;
    }

    /**
     * Set <p>List of tag types (optional, multiple selection, types 1 and 2 are queried by default if not passed)</p><p>Enum values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul>
     * @param Types <p>List of tag types (optional, multiple selection, types 1 and 2 are queried by default if not passed)</p><p>Enum values:</p><ul><li>1: GOVERNANCE_LABEL: Governance tag</li><li>2: CUSTOM_LABEL: Custom tag</li><li>3: PROPERTY_LABEL: Property tag</li><li>4: DESENSITIZATION_LABEL: Desensitization tag</li></ul>
     */
    public void setTypes(Long [] Types) {
        this.Types = Types;
    }

    /**
     * Get <p>Deprecated. Use Keyword instead. Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p> 
     * @return KeyWord <p>Deprecated. Use Keyword instead. Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
     */
    public String getKeyWord() {
        return this.KeyWord;
    }

    /**
     * Set <p>Deprecated. Use Keyword instead. Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
     * @param KeyWord <p>Deprecated. Use Keyword instead. Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
     */
    public void setKeyWord(String KeyWord) {
        this.KeyWord = KeyWord;
    }

    /**
     * Get <p>List of sorting methods (optional). By default, sorted by ID in descending order. Each item is in the format of "FieldName Direction"</p><p>Supported fields:</p><ul><li>CreateTime: Creation time</li><li>Id: Tag ID</li></ul><p>Supported directions: asc (ascending) and desc (descending), case-insensitive</p><p>⚠️ A parameter error is returned if the field name or direction is invalid</p> 
     * @return OrderBy <p>List of sorting methods (optional). By default, sorted by ID in descending order. Each item is in the format of "FieldName Direction"</p><p>Supported fields:</p><ul><li>CreateTime: Creation time</li><li>Id: Tag ID</li></ul><p>Supported directions: asc (ascending) and desc (descending), case-insensitive</p><p>⚠️ A parameter error is returned if the field name or direction is invalid</p>
     */
    public String [] getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>List of sorting methods (optional). By default, sorted by ID in descending order. Each item is in the format of "FieldName Direction"</p><p>Supported fields:</p><ul><li>CreateTime: Creation time</li><li>Id: Tag ID</li></ul><p>Supported directions: asc (ascending) and desc (descending), case-insensitive</p><p>⚠️ A parameter error is returned if the field name or direction is invalid</p>
     * @param OrderBy <p>List of sorting methods (optional). By default, sorted by ID in descending order. Each item is in the format of "FieldName Direction"</p><p>Supported fields:</p><ul><li>CreateTime: Creation time</li><li>Id: Tag ID</li></ul><p>Supported directions: asc (ascending) and desc (descending), case-insensitive</p><p>⚠️ A parameter error is returned if the field name or direction is invalid</p>
     */
    public void setOrderBy(String [] OrderBy) {
        this.OrderBy = OrderBy;
    }

    /**
     * Get <p>Source type filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: System tag (injected during system initialization)</li><li>2: Custom tag (created by users)</li></ul> 
     * @return SourceTypes <p>Source type filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: System tag (injected during system initialization)</li><li>2: Custom tag (created by users)</li></ul>
     */
    public Long [] getSourceTypes() {
        return this.SourceTypes;
    }

    /**
     * Set <p>Source type filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: System tag (injected during system initialization)</li><li>2: Custom tag (created by users)</li></ul>
     * @param SourceTypes <p>Source type filter (optional, no filtering if not passed)</p><p>Enum values:</p><ul><li>1: System tag (injected during system initialization)</li><li>2: Custom tag (created by users)</li></ul>
     */
    public void setSourceTypes(Long [] SourceTypes) {
        this.SourceTypes = SourceTypes;
    }

    /**
     * Get <p>Security compliance filter (optional, only valid for Type=4 desensitization tags, no filtering if not passed, case-sensitive)</p><p>Enum values:</p><ul><li>PII: Personally identifiable information</li><li>GDPR: EU General Data Protection Regulation</li><li>HIPAA: U.S. Health Insurance Portability and Accountability Act</li><li>PCI-DSS: Payment Card Industry Data Security Standard</li><li>CCPA: California Consumer Privacy Act</li><li>PDPA: Personal Data Protection Act</li></ul> 
     * @return SecurityTypes <p>Security compliance filter (optional, only valid for Type=4 desensitization tags, no filtering if not passed, case-sensitive)</p><p>Enum values:</p><ul><li>PII: Personally identifiable information</li><li>GDPR: EU General Data Protection Regulation</li><li>HIPAA: U.S. Health Insurance Portability and Accountability Act</li><li>PCI-DSS: Payment Card Industry Data Security Standard</li><li>CCPA: California Consumer Privacy Act</li><li>PDPA: Personal Data Protection Act</li></ul>
     */
    public String [] getSecurityTypes() {
        return this.SecurityTypes;
    }

    /**
     * Set <p>Security compliance filter (optional, only valid for Type=4 desensitization tags, no filtering if not passed, case-sensitive)</p><p>Enum values:</p><ul><li>PII: Personally identifiable information</li><li>GDPR: EU General Data Protection Regulation</li><li>HIPAA: U.S. Health Insurance Portability and Accountability Act</li><li>PCI-DSS: Payment Card Industry Data Security Standard</li><li>CCPA: California Consumer Privacy Act</li><li>PDPA: Personal Data Protection Act</li></ul>
     * @param SecurityTypes <p>Security compliance filter (optional, only valid for Type=4 desensitization tags, no filtering if not passed, case-sensitive)</p><p>Enum values:</p><ul><li>PII: Personally identifiable information</li><li>GDPR: EU General Data Protection Regulation</li><li>HIPAA: U.S. Health Insurance Portability and Accountability Act</li><li>PCI-DSS: Payment Card Industry Data Security Standard</li><li>CCPA: California Consumer Privacy Act</li><li>PDPA: Personal Data Protection Act</li></ul>
     */
    public void setSecurityTypes(String [] SecurityTypes) {
        this.SecurityTypes = SecurityTypes;
    }

    /**
     * Get <p>Policy association status filter (optional, only valid for Type=4 desensitization tags)</p><p>Enum values:</p><ul><li>0: No filtering (default)</li><li>1: Associated with a desensitization policy</li><li>2: Not associated with a desensitization policy</li></ul> 
     * @return PolicyBindStatus <p>Policy association status filter (optional, only valid for Type=4 desensitization tags)</p><p>Enum values:</p><ul><li>0: No filtering (default)</li><li>1: Associated with a desensitization policy</li><li>2: Not associated with a desensitization policy</li></ul>
     */
    public Long getPolicyBindStatus() {
        return this.PolicyBindStatus;
    }

    /**
     * Set <p>Policy association status filter (optional, only valid for Type=4 desensitization tags)</p><p>Enum values:</p><ul><li>0: No filtering (default)</li><li>1: Associated with a desensitization policy</li><li>2: Not associated with a desensitization policy</li></ul>
     * @param PolicyBindStatus <p>Policy association status filter (optional, only valid for Type=4 desensitization tags)</p><p>Enum values:</p><ul><li>0: No filtering (default)</li><li>1: Associated with a desensitization policy</li><li>2: Not associated with a desensitization policy</li></ul>
     */
    public void setPolicyBindStatus(Long PolicyBindStatus) {
        this.PolicyBindStatus = PolicyBindStatus;
    }

    /**
     * Get <p>Whether to query tenant-shared tags (optional): true - tags shared across workspaces, false - tags in the current workspace</p> 
     * @return Shared <p>Whether to query tenant-shared tags (optional): true - tags shared across workspaces, false - tags in the current workspace</p>
     */
    public Boolean getShared() {
        return this.Shared;
    }

    /**
     * Set <p>Whether to query tenant-shared tags (optional): true - tags shared across workspaces, false - tags in the current workspace</p>
     * @param Shared <p>Whether to query tenant-shared tags (optional): true - tags shared across workspaces, false - tags in the current workspace</p>
     */
    public void setShared(Boolean Shared) {
        this.Shared = Shared;
    }

    /**
     * Get <p>Page number (optional), starting from 1. Default value: 1</p> 
     * @return PageNumber <p>Page number (optional), starting from 1. Default value: 1</p>
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set <p>Page number (optional), starting from 1. Default value: 1</p>
     * @param PageNumber <p>Page number (optional), starting from 1. Default value: 1</p>
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get <p>Number of returned items per page (optional). Default value: 10. Minimum value: 10. Maximum value: 200</p> 
     * @return PageSize <p>Number of returned items per page (optional). Default value: 10. Minimum value: 10. Maximum value: 200</p>
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set <p>Number of returned items per page (optional). Default value: 10. Minimum value: 10. Maximum value: 200</p>
     * @param PageSize <p>Number of returned items per page (optional). Default value: 10. Minimum value: 10. Maximum value: 200</p>
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get <p>Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p> 
     * @return Keyword <p>Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
     * @param Keyword <p>Keyword (optional, fuzzy query by tag name, takes precedence over TagNames)</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    public ListTagsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListTagsRequest(ListTagsRequest source) {
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.TagNames != null) {
            this.TagNames = new String[source.TagNames.length];
            for (int i = 0; i < source.TagNames.length; i++) {
                this.TagNames[i] = new String(source.TagNames[i]);
            }
        }
        if (source.Control != null) {
            this.Control = new Long(source.Control);
        }
        if (source.Types != null) {
            this.Types = new Long[source.Types.length];
            for (int i = 0; i < source.Types.length; i++) {
                this.Types[i] = new Long(source.Types[i]);
            }
        }
        if (source.KeyWord != null) {
            this.KeyWord = new String(source.KeyWord);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String[source.OrderBy.length];
            for (int i = 0; i < source.OrderBy.length; i++) {
                this.OrderBy[i] = new String(source.OrderBy[i]);
            }
        }
        if (source.SourceTypes != null) {
            this.SourceTypes = new Long[source.SourceTypes.length];
            for (int i = 0; i < source.SourceTypes.length; i++) {
                this.SourceTypes[i] = new Long(source.SourceTypes[i]);
            }
        }
        if (source.SecurityTypes != null) {
            this.SecurityTypes = new String[source.SecurityTypes.length];
            for (int i = 0; i < source.SecurityTypes.length; i++) {
                this.SecurityTypes[i] = new String(source.SecurityTypes[i]);
            }
        }
        if (source.PolicyBindStatus != null) {
            this.PolicyBindStatus = new Long(source.PolicyBindStatus);
        }
        if (source.Shared != null) {
            this.Shared = new Boolean(source.Shared);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArraySimple(map, prefix + "TagNames.", this.TagNames);
        this.setParamSimple(map, prefix + "Control", this.Control);
        this.setParamArraySimple(map, prefix + "Types.", this.Types);
        this.setParamSimple(map, prefix + "KeyWord", this.KeyWord);
        this.setParamArraySimple(map, prefix + "OrderBy.", this.OrderBy);
        this.setParamArraySimple(map, prefix + "SourceTypes.", this.SourceTypes);
        this.setParamArraySimple(map, prefix + "SecurityTypes.", this.SecurityTypes);
        this.setParamSimple(map, prefix + "PolicyBindStatus", this.PolicyBindStatus);
        this.setParamSimple(map, prefix + "Shared", this.Shared);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);

    }
}

