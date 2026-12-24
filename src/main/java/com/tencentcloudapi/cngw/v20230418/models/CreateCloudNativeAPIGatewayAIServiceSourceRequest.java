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

public class CreateCloudNativeAPIGatewayAIServiceSourceRequest extends AbstractModel {

    /**
    * <p>Instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Source type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: mcp registry</li><li>Database: Database</li></ul>
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * <p>Service source name.</p>
    */
    @SerializedName("SourceName")
    @Expose
    private String SourceName;

    /**
    * <p>Source product: - TSFNacos: TSF Nacos</p>
    */
    @SerializedName("SourceProduct")
    @Expose
    private String SourceProduct;

    /**
    * <p>Source details.</p>
    */
    @SerializedName("SourceInfo")
    @Expose
    private CNAPIGwAIServiceSourceInfo SourceInfo;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get <p>Instance ID.</p> 
     * @return GatewayId <p>Instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Instance ID.</p>
     * @param GatewayId <p>Instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Source type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: mcp registry</li><li>Database: Database</li></ul> 
     * @return SourceType <p>Source type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: mcp registry</li><li>Database: Database</li></ul>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>Source type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: mcp registry</li><li>Database: Database</li></ul>
     * @param SourceType <p>Source type.</p><p>Enumeration values:</p><ul><li>MCPRegistry: mcp registry</li><li>Database: Database</li></ul>
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>Service source name.</p> 
     * @return SourceName <p>Service source name.</p>
     */
    public String getSourceName() {
        return this.SourceName;
    }

    /**
     * Set <p>Service source name.</p>
     * @param SourceName <p>Service source name.</p>
     */
    public void setSourceName(String SourceName) {
        this.SourceName = SourceName;
    }

    /**
     * Get <p>Source product: - TSFNacos: TSF Nacos</p> 
     * @return SourceProduct <p>Source product: - TSFNacos: TSF Nacos</p>
     */
    public String getSourceProduct() {
        return this.SourceProduct;
    }

    /**
     * Set <p>Source product: - TSFNacos: TSF Nacos</p>
     * @param SourceProduct <p>Source product: - TSFNacos: TSF Nacos</p>
     */
    public void setSourceProduct(String SourceProduct) {
        this.SourceProduct = SourceProduct;
    }

    /**
     * Get <p>Source details.</p> 
     * @return SourceInfo <p>Source details.</p>
     */
    public CNAPIGwAIServiceSourceInfo getSourceInfo() {
        return this.SourceInfo;
    }

    /**
     * Set <p>Source details.</p>
     * @param SourceInfo <p>Source details.</p>
     */
    public void setSourceInfo(CNAPIGwAIServiceSourceInfo SourceInfo) {
        this.SourceInfo = SourceInfo;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public CreateCloudNativeAPIGatewayAIServiceSourceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayAIServiceSourceRequest(CreateCloudNativeAPIGatewayAIServiceSourceRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.SourceName != null) {
            this.SourceName = new String(source.SourceName);
        }
        if (source.SourceProduct != null) {
            this.SourceProduct = new String(source.SourceProduct);
        }
        if (source.SourceInfo != null) {
            this.SourceInfo = new CNAPIGwAIServiceSourceInfo(source.SourceInfo);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "SourceName", this.SourceName);
        this.setParamSimple(map, prefix + "SourceProduct", this.SourceProduct);
        this.setParamObj(map, prefix + "SourceInfo.", this.SourceInfo);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

