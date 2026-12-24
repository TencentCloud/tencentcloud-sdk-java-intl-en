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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MainlandTravelPermitBackInfos extends AbstractModel {

    /**
    * String ID Type, e.g., Mainland Travel Permit for Taiwan Residents, Mainland Travel Permit for Hong Kong and Macao Residents
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Chinese Name on the back side of the card
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * ID Number on the back side of the card
    */
    @SerializedName("IDNumber")
    @Expose
    private String IDNumber;

    /**
    * Previous Permit Number
    */
    @SerializedName("HistoryNumber")
    @Expose
    private String HistoryNumber;

    /**
     * Get String ID Type, e.g., Mainland Travel Permit for Taiwan Residents, Mainland Travel Permit for Hong Kong and Macao Residents 
     * @return Type String ID Type, e.g., Mainland Travel Permit for Taiwan Residents, Mainland Travel Permit for Hong Kong and Macao Residents
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set String ID Type, e.g., Mainland Travel Permit for Taiwan Residents, Mainland Travel Permit for Hong Kong and Macao Residents
     * @param Type String ID Type, e.g., Mainland Travel Permit for Taiwan Residents, Mainland Travel Permit for Hong Kong and Macao Residents
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Chinese Name on the back side of the card 
     * @return Name Chinese Name on the back side of the card
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Chinese Name on the back side of the card
     * @param Name Chinese Name on the back side of the card
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get ID Number on the back side of the card 
     * @return IDNumber ID Number on the back side of the card
     */
    public String getIDNumber() {
        return this.IDNumber;
    }

    /**
     * Set ID Number on the back side of the card
     * @param IDNumber ID Number on the back side of the card
     */
    public void setIDNumber(String IDNumber) {
        this.IDNumber = IDNumber;
    }

    /**
     * Get Previous Permit Number 
     * @return HistoryNumber Previous Permit Number
     */
    public String getHistoryNumber() {
        return this.HistoryNumber;
    }

    /**
     * Set Previous Permit Number
     * @param HistoryNumber Previous Permit Number
     */
    public void setHistoryNumber(String HistoryNumber) {
        this.HistoryNumber = HistoryNumber;
    }

    public MainlandTravelPermitBackInfos() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MainlandTravelPermitBackInfos(MainlandTravelPermitBackInfos source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.IDNumber != null) {
            this.IDNumber = new String(source.IDNumber);
        }
        if (source.HistoryNumber != null) {
            this.HistoryNumber = new String(source.HistoryNumber);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "IDNumber", this.IDNumber);
        this.setParamSimple(map, prefix + "HistoryNumber", this.HistoryNumber);

    }
}

