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

public class ConditionMatch extends AbstractModel {

    /**
    * <p>Image ID match string (choose one of three, and only one can be non-empty).</p>
    */
    @SerializedName("ImageIDMatchString")
    @Expose
    private String ImageIDMatchString;

    /**
    * <p>Image name match string (choose one of three, and only one can be non-empty).</p>
    */
    @SerializedName("ImageNameMatchString")
    @Expose
    private String ImageNameMatchString;

    /**
    * <p>Image address match string (choose one of three, and only one can be non-empty).</p>
    */
    @SerializedName("ImageAddressMatchString")
    @Expose
    private String ImageAddressMatchString;

    /**
    * <p>Match condition. Valid values: EQUALS-equal to/NOT_EQUALS-not equal to/STARTS_WITH-starts with/NOT_STARTS_WITH-does not start with/ENDS_WITH-ends with/NOT_ENDS_WITH-does not end with/CONTAINS-contains/NOT_CONTAINS-does not contain</p>
    */
    @SerializedName("MatchType")
    @Expose
    private String MatchType;

    /**
    * <p>Node ID match string.</p>
    */
    @SerializedName("NodeIDMatchString")
    @Expose
    private String NodeIDMatchString;

    /**
    * <p>Node name match string.</p>
    */
    @SerializedName("NodeNameMatchString")
    @Expose
    private String NodeNameMatchString;

    /**
     * Get <p>Image ID match string (choose one of three, and only one can be non-empty).</p> 
     * @return ImageIDMatchString <p>Image ID match string (choose one of three, and only one can be non-empty).</p>
     */
    public String getImageIDMatchString() {
        return this.ImageIDMatchString;
    }

    /**
     * Set <p>Image ID match string (choose one of three, and only one can be non-empty).</p>
     * @param ImageIDMatchString <p>Image ID match string (choose one of three, and only one can be non-empty).</p>
     */
    public void setImageIDMatchString(String ImageIDMatchString) {
        this.ImageIDMatchString = ImageIDMatchString;
    }

    /**
     * Get <p>Image name match string (choose one of three, and only one can be non-empty).</p> 
     * @return ImageNameMatchString <p>Image name match string (choose one of three, and only one can be non-empty).</p>
     */
    public String getImageNameMatchString() {
        return this.ImageNameMatchString;
    }

    /**
     * Set <p>Image name match string (choose one of three, and only one can be non-empty).</p>
     * @param ImageNameMatchString <p>Image name match string (choose one of three, and only one can be non-empty).</p>
     */
    public void setImageNameMatchString(String ImageNameMatchString) {
        this.ImageNameMatchString = ImageNameMatchString;
    }

    /**
     * Get <p>Image address match string (choose one of three, and only one can be non-empty).</p> 
     * @return ImageAddressMatchString <p>Image address match string (choose one of three, and only one can be non-empty).</p>
     */
    public String getImageAddressMatchString() {
        return this.ImageAddressMatchString;
    }

    /**
     * Set <p>Image address match string (choose one of three, and only one can be non-empty).</p>
     * @param ImageAddressMatchString <p>Image address match string (choose one of three, and only one can be non-empty).</p>
     */
    public void setImageAddressMatchString(String ImageAddressMatchString) {
        this.ImageAddressMatchString = ImageAddressMatchString;
    }

    /**
     * Get <p>Match condition. Valid values: EQUALS-equal to/NOT_EQUALS-not equal to/STARTS_WITH-starts with/NOT_STARTS_WITH-does not start with/ENDS_WITH-ends with/NOT_ENDS_WITH-does not end with/CONTAINS-contains/NOT_CONTAINS-does not contain</p> 
     * @return MatchType <p>Match condition. Valid values: EQUALS-equal to/NOT_EQUALS-not equal to/STARTS_WITH-starts with/NOT_STARTS_WITH-does not start with/ENDS_WITH-ends with/NOT_ENDS_WITH-does not end with/CONTAINS-contains/NOT_CONTAINS-does not contain</p>
     */
    public String getMatchType() {
        return this.MatchType;
    }

    /**
     * Set <p>Match condition. Valid values: EQUALS-equal to/NOT_EQUALS-not equal to/STARTS_WITH-starts with/NOT_STARTS_WITH-does not start with/ENDS_WITH-ends with/NOT_ENDS_WITH-does not end with/CONTAINS-contains/NOT_CONTAINS-does not contain</p>
     * @param MatchType <p>Match condition. Valid values: EQUALS-equal to/NOT_EQUALS-not equal to/STARTS_WITH-starts with/NOT_STARTS_WITH-does not start with/ENDS_WITH-ends with/NOT_ENDS_WITH-does not end with/CONTAINS-contains/NOT_CONTAINS-does not contain</p>
     */
    public void setMatchType(String MatchType) {
        this.MatchType = MatchType;
    }

    /**
     * Get <p>Node ID match string.</p> 
     * @return NodeIDMatchString <p>Node ID match string.</p>
     */
    public String getNodeIDMatchString() {
        return this.NodeIDMatchString;
    }

    /**
     * Set <p>Node ID match string.</p>
     * @param NodeIDMatchString <p>Node ID match string.</p>
     */
    public void setNodeIDMatchString(String NodeIDMatchString) {
        this.NodeIDMatchString = NodeIDMatchString;
    }

    /**
     * Get <p>Node name match string.</p> 
     * @return NodeNameMatchString <p>Node name match string.</p>
     */
    public String getNodeNameMatchString() {
        return this.NodeNameMatchString;
    }

    /**
     * Set <p>Node name match string.</p>
     * @param NodeNameMatchString <p>Node name match string.</p>
     */
    public void setNodeNameMatchString(String NodeNameMatchString) {
        this.NodeNameMatchString = NodeNameMatchString;
    }

    public ConditionMatch() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConditionMatch(ConditionMatch source) {
        if (source.ImageIDMatchString != null) {
            this.ImageIDMatchString = new String(source.ImageIDMatchString);
        }
        if (source.ImageNameMatchString != null) {
            this.ImageNameMatchString = new String(source.ImageNameMatchString);
        }
        if (source.ImageAddressMatchString != null) {
            this.ImageAddressMatchString = new String(source.ImageAddressMatchString);
        }
        if (source.MatchType != null) {
            this.MatchType = new String(source.MatchType);
        }
        if (source.NodeIDMatchString != null) {
            this.NodeIDMatchString = new String(source.NodeIDMatchString);
        }
        if (source.NodeNameMatchString != null) {
            this.NodeNameMatchString = new String(source.NodeNameMatchString);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageIDMatchString", this.ImageIDMatchString);
        this.setParamSimple(map, prefix + "ImageNameMatchString", this.ImageNameMatchString);
        this.setParamSimple(map, prefix + "ImageAddressMatchString", this.ImageAddressMatchString);
        this.setParamSimple(map, prefix + "MatchType", this.MatchType);
        this.setParamSimple(map, prefix + "NodeIDMatchString", this.NodeIDMatchString);
        this.setParamSimple(map, prefix + "NodeNameMatchString", this.NodeNameMatchString);

    }
}

