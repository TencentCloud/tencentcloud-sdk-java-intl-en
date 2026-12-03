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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PacketMatchContent extends AbstractModel {

    /**
    * <p>Format type of the match Value.</p><p>Valid values:</p><ul><li>string: Plaintext string.</li><li>hex: Hexadecimal string.</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Match value. When Type=string, it is a plaintext string, for example, <code>GET /index</code>; When Type=hex, it is a hexadecimal string, for example, <code>0x7e2f68656c6c6f</code>.</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>Match start offset, calculated from the match start position (MatchBegin).</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>Inspection depth, that is, the maximum number of bytes to inspect starting from Offset.</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
    */
    @SerializedName("Depth")
    @Expose
    private Long Depth;

    /**
     * Get <p>Format type of the match Value.</p><p>Valid values:</p><ul><li>string: Plaintext string.</li><li>hex: Hexadecimal string.</li></ul> 
     * @return Type <p>Format type of the match Value.</p><p>Valid values:</p><ul><li>string: Plaintext string.</li><li>hex: Hexadecimal string.</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Format type of the match Value.</p><p>Valid values:</p><ul><li>string: Plaintext string.</li><li>hex: Hexadecimal string.</li></ul>
     * @param Type <p>Format type of the match Value.</p><p>Valid values:</p><ul><li>string: Plaintext string.</li><li>hex: Hexadecimal string.</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Match value. When Type=string, it is a plaintext string, for example, <code>GET /index</code>; When Type=hex, it is a hexadecimal string, for example, <code>0x7e2f68656c6c6f</code>.</p> 
     * @return Value <p>Match value. When Type=string, it is a plaintext string, for example, <code>GET /index</code>; When Type=hex, it is a hexadecimal string, for example, <code>0x7e2f68656c6c6f</code>.</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>Match value. When Type=string, it is a plaintext string, for example, <code>GET /index</code>; When Type=hex, it is a hexadecimal string, for example, <code>0x7e2f68656c6c6f</code>.</p>
     * @param Value <p>Match value. When Type=string, it is a plaintext string, for example, <code>GET /index</code>; When Type=hex, it is a hexadecimal string, for example, <code>0x7e2f68656c6c6f</code>.</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>Match start offset, calculated from the match start position (MatchBegin).</p><p>Value range: [0, 1500]</p><p>Unit: byte</p> 
     * @return Offset <p>Match start offset, calculated from the match start position (MatchBegin).</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>Match start offset, calculated from the match start position (MatchBegin).</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
     * @param Offset <p>Match start offset, calculated from the match start position (MatchBegin).</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>Inspection depth, that is, the maximum number of bytes to inspect starting from Offset.</p><p>Value range: [0, 1500]</p><p>Unit: byte</p> 
     * @return Depth <p>Inspection depth, that is, the maximum number of bytes to inspect starting from Offset.</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
     */
    public Long getDepth() {
        return this.Depth;
    }

    /**
     * Set <p>Inspection depth, that is, the maximum number of bytes to inspect starting from Offset.</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
     * @param Depth <p>Inspection depth, that is, the maximum number of bytes to inspect starting from Offset.</p><p>Value range: [0, 1500]</p><p>Unit: byte</p>
     */
    public void setDepth(Long Depth) {
        this.Depth = Depth;
    }

    public PacketMatchContent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PacketMatchContent(PacketMatchContent source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Depth != null) {
            this.Depth = new Long(source.Depth);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Depth", this.Depth);

    }
}

