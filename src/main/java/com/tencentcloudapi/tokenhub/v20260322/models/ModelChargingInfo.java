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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelChargingInfo extends AbstractModel {

    /**
    * Billing type. Valid values: Uniform (unified billing), Tiered (tiered billing).
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Billing item name. For tiered billing, it indicates the interval flag. For unified billing, it is empty.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Billing scenario, used to distinguish billing for different features of the same product.
    */
    @SerializedName("Scenario")
    @Expose
    private String Scenario;

    /**
    * Billing entry list. The sequence is the frontend display order.
    */
    @SerializedName("ChargingItems")
    @Expose
    private ModelChargingItem [] ChargingItems;

    /**
    * Billing unit. Values: TOKEN, COUNT, CREDIT, PICTURE.
    */
    @SerializedName("ChargeUnit")
    @Expose
    private String ChargeUnit;

    /**
    * Billing reference link.
    */
    @SerializedName("Reference")
    @Expose
    private String Reference;

    /**
     * Get Billing type. Valid values: Uniform (unified billing), Tiered (tiered billing). 
     * @return Type Billing type. Valid values: Uniform (unified billing), Tiered (tiered billing).
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Billing type. Valid values: Uniform (unified billing), Tiered (tiered billing).
     * @param Type Billing type. Valid values: Uniform (unified billing), Tiered (tiered billing).
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Billing item name. For tiered billing, it indicates the interval flag. For unified billing, it is empty. 
     * @return Name Billing item name. For tiered billing, it indicates the interval flag. For unified billing, it is empty.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Billing item name. For tiered billing, it indicates the interval flag. For unified billing, it is empty.
     * @param Name Billing item name. For tiered billing, it indicates the interval flag. For unified billing, it is empty.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Billing scenario, used to distinguish billing for different features of the same product. 
     * @return Scenario Billing scenario, used to distinguish billing for different features of the same product.
     */
    public String getScenario() {
        return this.Scenario;
    }

    /**
     * Set Billing scenario, used to distinguish billing for different features of the same product.
     * @param Scenario Billing scenario, used to distinguish billing for different features of the same product.
     */
    public void setScenario(String Scenario) {
        this.Scenario = Scenario;
    }

    /**
     * Get Billing entry list. The sequence is the frontend display order. 
     * @return ChargingItems Billing entry list. The sequence is the frontend display order.
     */
    public ModelChargingItem [] getChargingItems() {
        return this.ChargingItems;
    }

    /**
     * Set Billing entry list. The sequence is the frontend display order.
     * @param ChargingItems Billing entry list. The sequence is the frontend display order.
     */
    public void setChargingItems(ModelChargingItem [] ChargingItems) {
        this.ChargingItems = ChargingItems;
    }

    /**
     * Get Billing unit. Values: TOKEN, COUNT, CREDIT, PICTURE. 
     * @return ChargeUnit Billing unit. Values: TOKEN, COUNT, CREDIT, PICTURE.
     */
    public String getChargeUnit() {
        return this.ChargeUnit;
    }

    /**
     * Set Billing unit. Values: TOKEN, COUNT, CREDIT, PICTURE.
     * @param ChargeUnit Billing unit. Values: TOKEN, COUNT, CREDIT, PICTURE.
     */
    public void setChargeUnit(String ChargeUnit) {
        this.ChargeUnit = ChargeUnit;
    }

    /**
     * Get Billing reference link. 
     * @return Reference Billing reference link.
     */
    public String getReference() {
        return this.Reference;
    }

    /**
     * Set Billing reference link.
     * @param Reference Billing reference link.
     */
    public void setReference(String Reference) {
        this.Reference = Reference;
    }

    public ModelChargingInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelChargingInfo(ModelChargingInfo source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Scenario != null) {
            this.Scenario = new String(source.Scenario);
        }
        if (source.ChargingItems != null) {
            this.ChargingItems = new ModelChargingItem[source.ChargingItems.length];
            for (int i = 0; i < source.ChargingItems.length; i++) {
                this.ChargingItems[i] = new ModelChargingItem(source.ChargingItems[i]);
            }
        }
        if (source.ChargeUnit != null) {
            this.ChargeUnit = new String(source.ChargeUnit);
        }
        if (source.Reference != null) {
            this.Reference = new String(source.Reference);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Scenario", this.Scenario);
        this.setParamArrayObj(map, prefix + "ChargingItems.", this.ChargingItems);
        this.setParamSimple(map, prefix + "ChargeUnit", this.ChargeUnit);
        this.setParamSimple(map, prefix + "Reference", this.Reference);

    }
}

