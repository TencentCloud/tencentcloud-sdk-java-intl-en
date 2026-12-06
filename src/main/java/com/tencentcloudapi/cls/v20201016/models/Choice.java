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
package com.tencentcloudapi.cls.v20201016.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Choice extends AbstractModel {

    /**
    * <p>End flag, which can be stop, sensitive, or tool_calls.<br>stop indicates that the output ended normally.<br>sensitive indicates that the content failed security review.<br>tool_calls indicates a function call.</p><p>Note:<br>Some content may have been output, but the FinishReason value in a middle response segment is sensitive, indicating that the content failed security review. If your business scenario requires real-time text display, you need to withdraw the displayed content and replace it with a custom prompt, such as "I'm not able to answer this question. Let's talk about something else", to ensure the end-user experience.</p>
    */
    @SerializedName("FinishReason")
    @Expose
    private String FinishReason;

    /**
    * <p>Incremental return value, used for streaming calls.</p>
    */
    @SerializedName("Delta")
    @Expose
    private Delta Delta;

    /**
    * <p>Return value, used for non-streaming calls.</p>
    */
    @SerializedName("Message")
    @Expose
    private Message Message;

    /**
    * <p>Index value, used for streaming calls.</p>
    */
    @SerializedName("Index")
    @Expose
    private Long Index;

    /**
     * Get <p>End flag, which can be stop, sensitive, or tool_calls.<br>stop indicates that the output ended normally.<br>sensitive indicates that the content failed security review.<br>tool_calls indicates a function call.</p><p>Note:<br>Some content may have been output, but the FinishReason value in a middle response segment is sensitive, indicating that the content failed security review. If your business scenario requires real-time text display, you need to withdraw the displayed content and replace it with a custom prompt, such as "I'm not able to answer this question. Let's talk about something else", to ensure the end-user experience.</p> 
     * @return FinishReason <p>End flag, which can be stop, sensitive, or tool_calls.<br>stop indicates that the output ended normally.<br>sensitive indicates that the content failed security review.<br>tool_calls indicates a function call.</p><p>Note:<br>Some content may have been output, but the FinishReason value in a middle response segment is sensitive, indicating that the content failed security review. If your business scenario requires real-time text display, you need to withdraw the displayed content and replace it with a custom prompt, such as "I'm not able to answer this question. Let's talk about something else", to ensure the end-user experience.</p>
     */
    public String getFinishReason() {
        return this.FinishReason;
    }

    /**
     * Set <p>End flag, which can be stop, sensitive, or tool_calls.<br>stop indicates that the output ended normally.<br>sensitive indicates that the content failed security review.<br>tool_calls indicates a function call.</p><p>Note:<br>Some content may have been output, but the FinishReason value in a middle response segment is sensitive, indicating that the content failed security review. If your business scenario requires real-time text display, you need to withdraw the displayed content and replace it with a custom prompt, such as "I'm not able to answer this question. Let's talk about something else", to ensure the end-user experience.</p>
     * @param FinishReason <p>End flag, which can be stop, sensitive, or tool_calls.<br>stop indicates that the output ended normally.<br>sensitive indicates that the content failed security review.<br>tool_calls indicates a function call.</p><p>Note:<br>Some content may have been output, but the FinishReason value in a middle response segment is sensitive, indicating that the content failed security review. If your business scenario requires real-time text display, you need to withdraw the displayed content and replace it with a custom prompt, such as "I'm not able to answer this question. Let's talk about something else", to ensure the end-user experience.</p>
     */
    public void setFinishReason(String FinishReason) {
        this.FinishReason = FinishReason;
    }

    /**
     * Get <p>Incremental return value, used for streaming calls.</p> 
     * @return Delta <p>Incremental return value, used for streaming calls.</p>
     */
    public Delta getDelta() {
        return this.Delta;
    }

    /**
     * Set <p>Incremental return value, used for streaming calls.</p>
     * @param Delta <p>Incremental return value, used for streaming calls.</p>
     */
    public void setDelta(Delta Delta) {
        this.Delta = Delta;
    }

    /**
     * Get <p>Return value, used for non-streaming calls.</p> 
     * @return Message <p>Return value, used for non-streaming calls.</p>
     */
    public Message getMessage() {
        return this.Message;
    }

    /**
     * Set <p>Return value, used for non-streaming calls.</p>
     * @param Message <p>Return value, used for non-streaming calls.</p>
     */
    public void setMessage(Message Message) {
        this.Message = Message;
    }

    /**
     * Get <p>Index value, used for streaming calls.</p> 
     * @return Index <p>Index value, used for streaming calls.</p>
     */
    public Long getIndex() {
        return this.Index;
    }

    /**
     * Set <p>Index value, used for streaming calls.</p>
     * @param Index <p>Index value, used for streaming calls.</p>
     */
    public void setIndex(Long Index) {
        this.Index = Index;
    }

    public Choice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Choice(Choice source) {
        if (source.FinishReason != null) {
            this.FinishReason = new String(source.FinishReason);
        }
        if (source.Delta != null) {
            this.Delta = new Delta(source.Delta);
        }
        if (source.Message != null) {
            this.Message = new Message(source.Message);
        }
        if (source.Index != null) {
            this.Index = new Long(source.Index);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FinishReason", this.FinishReason);
        this.setParamObj(map, prefix + "Delta.", this.Delta);
        this.setParamObj(map, prefix + "Message.", this.Message);
        this.setParamSimple(map, prefix + "Index", this.Index);

    }
}

