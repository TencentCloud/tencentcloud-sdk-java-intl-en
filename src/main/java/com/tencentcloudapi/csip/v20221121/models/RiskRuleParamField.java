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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RiskRuleParamField extends AbstractModel {

    /**
    * <p>Parameter name</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Value type</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Control type</p>
    */
    @SerializedName("InputType")
    @Expose
    private String InputType;

    /**
    * <p>Threshold name</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>Threshold description</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Default value</p>
    */
    @SerializedName("DefaultValue")
    @Expose
    private String DefaultValue;

    /**
    * <p>Optional</p>
    */
    @SerializedName("SelectOption")
    @Expose
    private RiskRuleParamOption [] SelectOption;

    /**
    * <p>Format validator name</p>
    */
    @SerializedName("Rule")
    @Expose
    private String Rule;

    /**
    * <p>Minimum value</p>
    */
    @SerializedName("Min")
    @Expose
    private Long Min;

    /**
    * <p>Maximum value</p>
    */
    @SerializedName("Max")
    @Expose
    private Long Max;

    /**
    * <p>Minimum number of elements</p>
    */
    @SerializedName("MinItems")
    @Expose
    private Long MinItems;

    /**
    * <p>Maximum number of elements</p>
    */
    @SerializedName("MaxItems")
    @Expose
    private Long MaxItems;

    /**
     * Get <p>Parameter name</p> 
     * @return Key <p>Parameter name</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>Parameter name</p>
     * @param Key <p>Parameter name</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Value type</p> 
     * @return Type <p>Value type</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Value type</p>
     * @param Type <p>Value type</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Control type</p> 
     * @return InputType <p>Control type</p>
     */
    public String getInputType() {
        return this.InputType;
    }

    /**
     * Set <p>Control type</p>
     * @param InputType <p>Control type</p>
     */
    public void setInputType(String InputType) {
        this.InputType = InputType;
    }

    /**
     * Get <p>Threshold name</p> 
     * @return Label <p>Threshold name</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>Threshold name</p>
     * @param Label <p>Threshold name</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>Threshold description</p> 
     * @return Description <p>Threshold description</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Threshold description</p>
     * @param Description <p>Threshold description</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Default value</p> 
     * @return DefaultValue <p>Default value</p>
     */
    public String getDefaultValue() {
        return this.DefaultValue;
    }

    /**
     * Set <p>Default value</p>
     * @param DefaultValue <p>Default value</p>
     */
    public void setDefaultValue(String DefaultValue) {
        this.DefaultValue = DefaultValue;
    }

    /**
     * Get <p>Optional</p> 
     * @return SelectOption <p>Optional</p>
     */
    public RiskRuleParamOption [] getSelectOption() {
        return this.SelectOption;
    }

    /**
     * Set <p>Optional</p>
     * @param SelectOption <p>Optional</p>
     */
    public void setSelectOption(RiskRuleParamOption [] SelectOption) {
        this.SelectOption = SelectOption;
    }

    /**
     * Get <p>Format validator name</p> 
     * @return Rule <p>Format validator name</p>
     */
    public String getRule() {
        return this.Rule;
    }

    /**
     * Set <p>Format validator name</p>
     * @param Rule <p>Format validator name</p>
     */
    public void setRule(String Rule) {
        this.Rule = Rule;
    }

    /**
     * Get <p>Minimum value</p> 
     * @return Min <p>Minimum value</p>
     */
    public Long getMin() {
        return this.Min;
    }

    /**
     * Set <p>Minimum value</p>
     * @param Min <p>Minimum value</p>
     */
    public void setMin(Long Min) {
        this.Min = Min;
    }

    /**
     * Get <p>Maximum value</p> 
     * @return Max <p>Maximum value</p>
     */
    public Long getMax() {
        return this.Max;
    }

    /**
     * Set <p>Maximum value</p>
     * @param Max <p>Maximum value</p>
     */
    public void setMax(Long Max) {
        this.Max = Max;
    }

    /**
     * Get <p>Minimum number of elements</p> 
     * @return MinItems <p>Minimum number of elements</p>
     */
    public Long getMinItems() {
        return this.MinItems;
    }

    /**
     * Set <p>Minimum number of elements</p>
     * @param MinItems <p>Minimum number of elements</p>
     */
    public void setMinItems(Long MinItems) {
        this.MinItems = MinItems;
    }

    /**
     * Get <p>Maximum number of elements</p> 
     * @return MaxItems <p>Maximum number of elements</p>
     */
    public Long getMaxItems() {
        return this.MaxItems;
    }

    /**
     * Set <p>Maximum number of elements</p>
     * @param MaxItems <p>Maximum number of elements</p>
     */
    public void setMaxItems(Long MaxItems) {
        this.MaxItems = MaxItems;
    }

    public RiskRuleParamField() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleParamField(RiskRuleParamField source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.InputType != null) {
            this.InputType = new String(source.InputType);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.DefaultValue != null) {
            this.DefaultValue = new String(source.DefaultValue);
        }
        if (source.SelectOption != null) {
            this.SelectOption = new RiskRuleParamOption[source.SelectOption.length];
            for (int i = 0; i < source.SelectOption.length; i++) {
                this.SelectOption[i] = new RiskRuleParamOption(source.SelectOption[i]);
            }
        }
        if (source.Rule != null) {
            this.Rule = new String(source.Rule);
        }
        if (source.Min != null) {
            this.Min = new Long(source.Min);
        }
        if (source.Max != null) {
            this.Max = new Long(source.Max);
        }
        if (source.MinItems != null) {
            this.MinItems = new Long(source.MinItems);
        }
        if (source.MaxItems != null) {
            this.MaxItems = new Long(source.MaxItems);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "InputType", this.InputType);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "DefaultValue", this.DefaultValue);
        this.setParamArrayObj(map, prefix + "SelectOption.", this.SelectOption);
        this.setParamSimple(map, prefix + "Rule", this.Rule);
        this.setParamSimple(map, prefix + "Min", this.Min);
        this.setParamSimple(map, prefix + "Max", this.Max);
        this.setParamSimple(map, prefix + "MinItems", this.MinItems);
        this.setParamSimple(map, prefix + "MaxItems", this.MaxItems);

    }
}

