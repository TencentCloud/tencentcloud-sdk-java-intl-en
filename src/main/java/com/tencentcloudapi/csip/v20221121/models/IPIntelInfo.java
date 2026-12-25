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

public class IPIntelInfo extends AbstractModel {

    /**
    * <p>Threat intelligence tags (such as common trojan, vulnerable software, and password-stealing trojan).</p>
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
    * <p>Analysis basis.</p>
    */
    @SerializedName("Basis")
    @Expose
    private String Basis;

    /**
    * <p>ISP.</p>
    */
    @SerializedName("ISP")
    @Expose
    private String ISP;

    /**
    * <p>Geolocation.</p>
    */
    @SerializedName("Location")
    @Expose
    private String Location;

    /**
    * <p>Family or gang.</p>
    */
    @SerializedName("Characteristic")
    @Expose
    private String Characteristic;

    /**
    * <p>IP profile.</p>
    */
    @SerializedName("Purpose")
    @Expose
    private String Purpose;

    /**
    * <p>List of reverse-resolved domain names.</p>
    */
    @SerializedName("Referer")
    @Expose
    private DomainInfo [] Referer;

    /**
     * Get <p>Threat intelligence tags (such as common trojan, vulnerable software, and password-stealing trojan).</p> 
     * @return Tags <p>Threat intelligence tags (such as common trojan, vulnerable software, and password-stealing trojan).</p>
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Threat intelligence tags (such as common trojan, vulnerable software, and password-stealing trojan).</p>
     * @param Tags <p>Threat intelligence tags (such as common trojan, vulnerable software, and password-stealing trojan).</p>
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Analysis basis.</p> 
     * @return Basis <p>Analysis basis.</p>
     */
    public String getBasis() {
        return this.Basis;
    }

    /**
     * Set <p>Analysis basis.</p>
     * @param Basis <p>Analysis basis.</p>
     */
    public void setBasis(String Basis) {
        this.Basis = Basis;
    }

    /**
     * Get <p>ISP.</p> 
     * @return ISP <p>ISP.</p>
     */
    public String getISP() {
        return this.ISP;
    }

    /**
     * Set <p>ISP.</p>
     * @param ISP <p>ISP.</p>
     */
    public void setISP(String ISP) {
        this.ISP = ISP;
    }

    /**
     * Get <p>Geolocation.</p> 
     * @return Location <p>Geolocation.</p>
     */
    public String getLocation() {
        return this.Location;
    }

    /**
     * Set <p>Geolocation.</p>
     * @param Location <p>Geolocation.</p>
     */
    public void setLocation(String Location) {
        this.Location = Location;
    }

    /**
     * Get <p>Family or gang.</p> 
     * @return Characteristic <p>Family or gang.</p>
     */
    public String getCharacteristic() {
        return this.Characteristic;
    }

    /**
     * Set <p>Family or gang.</p>
     * @param Characteristic <p>Family or gang.</p>
     */
    public void setCharacteristic(String Characteristic) {
        this.Characteristic = Characteristic;
    }

    /**
     * Get <p>IP profile.</p> 
     * @return Purpose <p>IP profile.</p>
     */
    public String getPurpose() {
        return this.Purpose;
    }

    /**
     * Set <p>IP profile.</p>
     * @param Purpose <p>IP profile.</p>
     */
    public void setPurpose(String Purpose) {
        this.Purpose = Purpose;
    }

    /**
     * Get <p>List of reverse-resolved domain names.</p> 
     * @return Referer <p>List of reverse-resolved domain names.</p>
     */
    public DomainInfo [] getReferer() {
        return this.Referer;
    }

    /**
     * Set <p>List of reverse-resolved domain names.</p>
     * @param Referer <p>List of reverse-resolved domain names.</p>
     */
    public void setReferer(DomainInfo [] Referer) {
        this.Referer = Referer;
    }

    public IPIntelInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public IPIntelInfo(IPIntelInfo source) {
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
        if (source.Basis != null) {
            this.Basis = new String(source.Basis);
        }
        if (source.ISP != null) {
            this.ISP = new String(source.ISP);
        }
        if (source.Location != null) {
            this.Location = new String(source.Location);
        }
        if (source.Characteristic != null) {
            this.Characteristic = new String(source.Characteristic);
        }
        if (source.Purpose != null) {
            this.Purpose = new String(source.Purpose);
        }
        if (source.Referer != null) {
            this.Referer = new DomainInfo[source.Referer.length];
            for (int i = 0; i < source.Referer.length; i++) {
                this.Referer[i] = new DomainInfo(source.Referer[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Basis", this.Basis);
        this.setParamSimple(map, prefix + "ISP", this.ISP);
        this.setParamSimple(map, prefix + "Location", this.Location);
        this.setParamSimple(map, prefix + "Characteristic", this.Characteristic);
        this.setParamSimple(map, prefix + "Purpose", this.Purpose);
        this.setParamArrayObj(map, prefix + "Referer.", this.Referer);

    }
}

