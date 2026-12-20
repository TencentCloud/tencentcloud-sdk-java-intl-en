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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QueryCondition extends AbstractModel {

    /**
    * <p>key of the filter condition.</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Filter condition operator. Valid operator types:</p><li>equals: equal to</li><li>notEquals: not equal to</li><li>include: includes</li><li>notInclude: does not include</li><li>startWith: starts with the value</li><li>notStartWith: does not start with the value</li><li>endWith: ends with the value</li><li>notEndWith: does not end with the value</li>
    */
    @SerializedName("Operator")
    @Expose
    private String Operator;

    /**
    * <p>Value of the filter condition.</p>
    */
    @SerializedName("Value")
    @Expose
    private String [] Value;

    /**
     * Get <p>key of the filter condition.</p> 
     * @return Key <p>key of the filter condition.</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>key of the filter condition.</p>
     * @param Key <p>key of the filter condition.</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Filter condition operator. Valid operator types:</p><li>equals: equal to</li><li>notEquals: not equal to</li><li>include: includes</li><li>notInclude: does not include</li><li>startWith: starts with the value</li><li>notStartWith: does not start with the value</li><li>endWith: ends with the value</li><li>notEndWith: does not end with the value</li> 
     * @return Operator <p>Filter condition operator. Valid operator types:</p><li>equals: equal to</li><li>notEquals: not equal to</li><li>include: includes</li><li>notInclude: does not include</li><li>startWith: starts with the value</li><li>notStartWith: does not start with the value</li><li>endWith: ends with the value</li><li>notEndWith: does not end with the value</li>
     */
    public String getOperator() {
        return this.Operator;
    }

    /**
     * Set <p>Filter condition operator. Valid operator types:</p><li>equals: equal to</li><li>notEquals: not equal to</li><li>include: includes</li><li>notInclude: does not include</li><li>startWith: starts with the value</li><li>notStartWith: does not start with the value</li><li>endWith: ends with the value</li><li>notEndWith: does not end with the value</li>
     * @param Operator <p>Filter condition operator. Valid operator types:</p><li>equals: equal to</li><li>notEquals: not equal to</li><li>include: includes</li><li>notInclude: does not include</li><li>startWith: starts with the value</li><li>notStartWith: does not start with the value</li><li>endWith: ends with the value</li><li>notEndWith: does not end with the value</li>
     */
    public void setOperator(String Operator) {
        this.Operator = Operator;
    }

    /**
     * Get <p>Value of the filter condition.</p> 
     * @return Value <p>Value of the filter condition.</p>
     */
    public String [] getValue() {
        return this.Value;
    }

    /**
     * Set <p>Value of the filter condition.</p>
     * @param Value <p>Value of the filter condition.</p>
     */
    public void setValue(String [] Value) {
        this.Value = Value;
    }

    public QueryCondition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QueryCondition(QueryCondition source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Operator != null) {
            this.Operator = new String(source.Operator);
        }
        if (source.Value != null) {
            this.Value = new String[source.Value.length];
            for (int i = 0; i < source.Value.length; i++) {
                this.Value[i] = new String(source.Value[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Operator", this.Operator);
        this.setParamArraySimple(map, prefix + "Value.", this.Value);

    }
}

