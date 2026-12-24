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

public class CNAPIGwMCPToolParam extends AbstractModel {

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Parameter type.</p><p>Valid values:</p><ul><li>string: String</li><li>number: Number</li><li>boolean: Boolean</li><li>array: Array</li><li>object: Object</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Required.</p>
    */
    @SerializedName("Required")
    @Expose
    private Boolean Required;

    /**
    * <p>Location.</p><p>Enumeration values:</p><ul><li>query</li><li>path</li><li>header</li><li>body</li></ul>
    */
    @SerializedName("Position")
    @Expose
    private String Position;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Default value.</p>
    */
    @SerializedName("Default")
    @Expose
    private String Default;

    /**
    * <p>Array elements.</p>
    */
    @SerializedName("Items")
    @Expose
    private CNAPIGwMCPToolParam Items;

    /**
    * <p>Object properties.</p>
    */
    @SerializedName("Properties")
    @Expose
    private CNAPIGwMCPToolParam [] Properties;

    /**
    * <p>Name for forwarding to the backend.</p><p>If not specified, the original name is used.</p>
    */
    @SerializedName("BackendName")
    @Expose
    private String BackendName;

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Parameter type.</p><p>Valid values:</p><ul><li>string: String</li><li>number: Number</li><li>boolean: Boolean</li><li>array: Array</li><li>object: Object</li></ul> 
     * @return Type <p>Parameter type.</p><p>Valid values:</p><ul><li>string: String</li><li>number: Number</li><li>boolean: Boolean</li><li>array: Array</li><li>object: Object</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Parameter type.</p><p>Valid values:</p><ul><li>string: String</li><li>number: Number</li><li>boolean: Boolean</li><li>array: Array</li><li>object: Object</li></ul>
     * @param Type <p>Parameter type.</p><p>Valid values:</p><ul><li>string: String</li><li>number: Number</li><li>boolean: Boolean</li><li>array: Array</li><li>object: Object</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Required.</p> 
     * @return Required <p>Required.</p>
     */
    public Boolean getRequired() {
        return this.Required;
    }

    /**
     * Set <p>Required.</p>
     * @param Required <p>Required.</p>
     */
    public void setRequired(Boolean Required) {
        this.Required = Required;
    }

    /**
     * Get <p>Location.</p><p>Enumeration values:</p><ul><li>query</li><li>path</li><li>header</li><li>body</li></ul> 
     * @return Position <p>Location.</p><p>Enumeration values:</p><ul><li>query</li><li>path</li><li>header</li><li>body</li></ul>
     */
    public String getPosition() {
        return this.Position;
    }

    /**
     * Set <p>Location.</p><p>Enumeration values:</p><ul><li>query</li><li>path</li><li>header</li><li>body</li></ul>
     * @param Position <p>Location.</p><p>Enumeration values:</p><ul><li>query</li><li>path</li><li>header</li><li>body</li></ul>
     */
    public void setPosition(String Position) {
        this.Position = Position;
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
     * Get <p>Default value.</p> 
     * @return Default <p>Default value.</p>
     */
    public String getDefault() {
        return this.Default;
    }

    /**
     * Set <p>Default value.</p>
     * @param Default <p>Default value.</p>
     */
    public void setDefault(String Default) {
        this.Default = Default;
    }

    /**
     * Get <p>Array elements.</p> 
     * @return Items <p>Array elements.</p>
     */
    public CNAPIGwMCPToolParam getItems() {
        return this.Items;
    }

    /**
     * Set <p>Array elements.</p>
     * @param Items <p>Array elements.</p>
     */
    public void setItems(CNAPIGwMCPToolParam Items) {
        this.Items = Items;
    }

    /**
     * Get <p>Object properties.</p> 
     * @return Properties <p>Object properties.</p>
     */
    public CNAPIGwMCPToolParam [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>Object properties.</p>
     * @param Properties <p>Object properties.</p>
     */
    public void setProperties(CNAPIGwMCPToolParam [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>Name for forwarding to the backend.</p><p>If not specified, the original name is used.</p> 
     * @return BackendName <p>Name for forwarding to the backend.</p><p>If not specified, the original name is used.</p>
     */
    public String getBackendName() {
        return this.BackendName;
    }

    /**
     * Set <p>Name for forwarding to the backend.</p><p>If not specified, the original name is used.</p>
     * @param BackendName <p>Name for forwarding to the backend.</p><p>If not specified, the original name is used.</p>
     */
    public void setBackendName(String BackendName) {
        this.BackendName = BackendName;
    }

    public CNAPIGwMCPToolParam() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwMCPToolParam(CNAPIGwMCPToolParam source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Required != null) {
            this.Required = new Boolean(source.Required);
        }
        if (source.Position != null) {
            this.Position = new String(source.Position);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Default != null) {
            this.Default = new String(source.Default);
        }
        if (source.Items != null) {
            this.Items = new CNAPIGwMCPToolParam(source.Items);
        }
        if (source.Properties != null) {
            this.Properties = new CNAPIGwMCPToolParam[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new CNAPIGwMCPToolParam(source.Properties[i]);
            }
        }
        if (source.BackendName != null) {
            this.BackendName = new String(source.BackendName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Required", this.Required);
        this.setParamSimple(map, prefix + "Position", this.Position);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Default", this.Default);
        this.setParamObj(map, prefix + "Items.", this.Items);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamSimple(map, prefix + "BackendName", this.BackendName);

    }
}

