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

public class LocationInfo extends AbstractModel {

    /**
    * Storage location name.
    */
    @SerializedName("LocationName")
    @Expose
    private String LocationName;

    /**
    * Storage location URI.
    */
    @SerializedName("LocationUri")
    @Expose
    private String LocationUri;

    /**
    * Storage location description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Storage location attributes.
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
    * Audit information.
    */
    @SerializedName("Audit")
    @Expose
    private Audit Audit;

    /**
     * Get Storage location name. 
     * @return LocationName Storage location name.
     */
    public String getLocationName() {
        return this.LocationName;
    }

    /**
     * Set Storage location name.
     * @param LocationName Storage location name.
     */
    public void setLocationName(String LocationName) {
        this.LocationName = LocationName;
    }

    /**
     * Get Storage location URI. 
     * @return LocationUri Storage location URI.
     */
    public String getLocationUri() {
        return this.LocationUri;
    }

    /**
     * Set Storage location URI.
     * @param LocationUri Storage location URI.
     */
    public void setLocationUri(String LocationUri) {
        this.LocationUri = LocationUri;
    }

    /**
     * Get Storage location description. 
     * @return Comment Storage location description.
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Storage location description.
     * @param Comment Storage location description.
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Storage location attributes. 
     * @return Properties Storage location attributes.
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set Storage location attributes.
     * @param Properties Storage location attributes.
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get Audit information. 
     * @return Audit Audit information.
     */
    public Audit getAudit() {
        return this.Audit;
    }

    /**
     * Set Audit information.
     * @param Audit Audit information.
     */
    public void setAudit(Audit Audit) {
        this.Audit = Audit;
    }

    public LocationInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LocationInfo(LocationInfo source) {
        if (source.LocationName != null) {
            this.LocationName = new String(source.LocationName);
        }
        if (source.LocationUri != null) {
            this.LocationUri = new String(source.LocationUri);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
        if (source.Audit != null) {
            this.Audit = new Audit(source.Audit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LocationName", this.LocationName);
        this.setParamSimple(map, prefix + "LocationUri", this.LocationUri);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamObj(map, prefix + "Audit.", this.Audit);

    }
}

