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

public class CreateAIGWMAGRequest extends AbstractModel {

    /**
    * <p>Gateway instance id.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MAG name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>List of model names.</p>
    */
    @SerializedName("ModelNames")
    @Expose
    private String [] ModelNames;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Model and provider details.</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private AIGWAllowedModel [] AllowedModels;

    /**
     * Get <p>Gateway instance id.</p> 
     * @return GatewayId <p>Gateway instance id.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance id.</p>
     * @param GatewayId <p>Gateway instance id.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>MAG name.</p> 
     * @return Name <p>MAG name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MAG name.</p>
     * @param Name <p>MAG name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>List of model names.</p> 
     * @return ModelNames <p>List of model names.</p>
     */
    public String [] getModelNames() {
        return this.ModelNames;
    }

    /**
     * Set <p>List of model names.</p>
     * @param ModelNames <p>List of model names.</p>
     */
    public void setModelNames(String [] ModelNames) {
        this.ModelNames = ModelNames;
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

    /**
     * Get <p>Model and provider details.</p> 
     * @return AllowedModels <p>Model and provider details.</p>
     */
    public AIGWAllowedModel [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>Model and provider details.</p>
     * @param AllowedModels <p>Model and provider details.</p>
     */
    public void setAllowedModels(AIGWAllowedModel [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    public CreateAIGWMAGRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAIGWMAGRequest(CreateAIGWMAGRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ModelNames != null) {
            this.ModelNames = new String[source.ModelNames.length];
            for (int i = 0; i < source.ModelNames.length; i++) {
                this.ModelNames[i] = new String(source.ModelNames[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.AllowedModels != null) {
            this.AllowedModels = new AIGWAllowedModel[source.AllowedModels.length];
            for (int i = 0; i < source.AllowedModels.length; i++) {
                this.AllowedModels[i] = new AIGWAllowedModel(source.AllowedModels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "ModelNames.", this.ModelNames);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "AllowedModels.", this.AllowedModels);

    }
}

