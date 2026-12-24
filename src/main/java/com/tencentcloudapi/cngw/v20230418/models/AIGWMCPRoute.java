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

public class AIGWMCPRoute extends AbstractModel {

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Route expression.</p>
    */
    @SerializedName("Expression")
    @Expose
    private String Expression;

    /**
    * <p>Header matching rule.</p>
    */
    @SerializedName("HeaderMatch")
    @Expose
    private AIGWHeaderRule [] HeaderMatch;

    /**
    * <p>Whether it is the default route.</p><p>Enumeration values:</p><ul><li>true: Yes</li><li>false: No</li></ul>
    */
    @SerializedName("IsDefault")
    @Expose
    private Boolean IsDefault;

    /**
    * <p>http path</p>
    */
    @SerializedName("Methods")
    @Expose
    private String [] Methods;

    /**
    * <p>Route name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Route path.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Path matching method.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
    */
    @SerializedName("PathMatchType")
    @Expose
    private String PathMatchType;

    /**
    * <p>Priority.</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * <p>Route ID.</p>
    */
    @SerializedName("RouteId")
    @Expose
    private String RouteId;

    /**
    * <p>Enablement/disablement status.</p><p>Enumeration values:</p><ul><li>Enabled: Enable</li><li>Disabled: Disable</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>Whether to enable the feature of retaining the original Host.</p>
    */
    @SerializedName("PreserveHost")
    @Expose
    private Boolean PreserveHost;

    /**
    * <p>Route description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Route expression.</p> 
     * @return Expression <p>Route expression.</p>
     */
    public String getExpression() {
        return this.Expression;
    }

    /**
     * Set <p>Route expression.</p>
     * @param Expression <p>Route expression.</p>
     */
    public void setExpression(String Expression) {
        this.Expression = Expression;
    }

    /**
     * Get <p>Header matching rule.</p> 
     * @return HeaderMatch <p>Header matching rule.</p>
     */
    public AIGWHeaderRule [] getHeaderMatch() {
        return this.HeaderMatch;
    }

    /**
     * Set <p>Header matching rule.</p>
     * @param HeaderMatch <p>Header matching rule.</p>
     */
    public void setHeaderMatch(AIGWHeaderRule [] HeaderMatch) {
        this.HeaderMatch = HeaderMatch;
    }

    /**
     * Get <p>Whether it is the default route.</p><p>Enumeration values:</p><ul><li>true: Yes</li><li>false: No</li></ul> 
     * @return IsDefault <p>Whether it is the default route.</p><p>Enumeration values:</p><ul><li>true: Yes</li><li>false: No</li></ul>
     */
    public Boolean getIsDefault() {
        return this.IsDefault;
    }

    /**
     * Set <p>Whether it is the default route.</p><p>Enumeration values:</p><ul><li>true: Yes</li><li>false: No</li></ul>
     * @param IsDefault <p>Whether it is the default route.</p><p>Enumeration values:</p><ul><li>true: Yes</li><li>false: No</li></ul>
     */
    public void setIsDefault(Boolean IsDefault) {
        this.IsDefault = IsDefault;
    }

    /**
     * Get <p>http path</p> 
     * @return Methods <p>http path</p>
     */
    public String [] getMethods() {
        return this.Methods;
    }

    /**
     * Set <p>http path</p>
     * @param Methods <p>http path</p>
     */
    public void setMethods(String [] Methods) {
        this.Methods = Methods;
    }

    /**
     * Get <p>Route name.</p> 
     * @return Name <p>Route name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Route name.</p>
     * @param Name <p>Route name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Route path.</p> 
     * @return Path <p>Route path.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Route path.</p>
     * @param Path <p>Route path.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>Path matching method.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul> 
     * @return PathMatchType <p>Path matching method.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
     */
    public String getPathMatchType() {
        return this.PathMatchType;
    }

    /**
     * Set <p>Path matching method.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
     * @param PathMatchType <p>Path matching method.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
     */
    public void setPathMatchType(String PathMatchType) {
        this.PathMatchType = PathMatchType;
    }

    /**
     * Get <p>Priority.</p> 
     * @return Priority <p>Priority.</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>Priority.</p>
     * @param Priority <p>Priority.</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    /**
     * Get <p>Route ID.</p> 
     * @return RouteId <p>Route ID.</p>
     */
    public String getRouteId() {
        return this.RouteId;
    }

    /**
     * Set <p>Route ID.</p>
     * @param RouteId <p>Route ID.</p>
     */
    public void setRouteId(String RouteId) {
        this.RouteId = RouteId;
    }

    /**
     * Get <p>Enablement/disablement status.</p><p>Enumeration values:</p><ul><li>Enabled: Enable</li><li>Disabled: Disable</li></ul> 
     * @return Status <p>Enablement/disablement status.</p><p>Enumeration values:</p><ul><li>Enabled: Enable</li><li>Disabled: Disable</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Enablement/disablement status.</p><p>Enumeration values:</p><ul><li>Enabled: Enable</li><li>Disabled: Disable</li></ul>
     * @param Status <p>Enablement/disablement status.</p><p>Enumeration values:</p><ul><li>Enabled: Enable</li><li>Disabled: Disable</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>Whether to enable the feature of retaining the original Host.</p> 
     * @return PreserveHost <p>Whether to enable the feature of retaining the original Host.</p>
     */
    public Boolean getPreserveHost() {
        return this.PreserveHost;
    }

    /**
     * Set <p>Whether to enable the feature of retaining the original Host.</p>
     * @param PreserveHost <p>Whether to enable the feature of retaining the original Host.</p>
     */
    public void setPreserveHost(Boolean PreserveHost) {
        this.PreserveHost = PreserveHost;
    }

    /**
     * Get <p>Route description.</p> 
     * @return Description <p>Route description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Route description.</p>
     * @param Description <p>Route description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public AIGWMCPRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPRoute(AIGWMCPRoute source) {
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Expression != null) {
            this.Expression = new String(source.Expression);
        }
        if (source.HeaderMatch != null) {
            this.HeaderMatch = new AIGWHeaderRule[source.HeaderMatch.length];
            for (int i = 0; i < source.HeaderMatch.length; i++) {
                this.HeaderMatch[i] = new AIGWHeaderRule(source.HeaderMatch[i]);
            }
        }
        if (source.IsDefault != null) {
            this.IsDefault = new Boolean(source.IsDefault);
        }
        if (source.Methods != null) {
            this.Methods = new String[source.Methods.length];
            for (int i = 0; i < source.Methods.length; i++) {
                this.Methods[i] = new String(source.Methods[i]);
            }
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.PathMatchType != null) {
            this.PathMatchType = new String(source.PathMatchType);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.RouteId != null) {
            this.RouteId = new String(source.RouteId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.PreserveHost != null) {
            this.PreserveHost = new Boolean(source.PreserveHost);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Expression", this.Expression);
        this.setParamArrayObj(map, prefix + "HeaderMatch.", this.HeaderMatch);
        this.setParamSimple(map, prefix + "IsDefault", this.IsDefault);
        this.setParamArraySimple(map, prefix + "Methods.", this.Methods);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "PathMatchType", this.PathMatchType);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamSimple(map, prefix + "RouteId", this.RouteId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "PreserveHost", this.PreserveHost);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

