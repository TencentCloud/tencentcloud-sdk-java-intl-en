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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class HotWordsTemplate extends AbstractModel {

    /**
    * <p>Template ID. This parameter is not required when calling CreateHotWordsTemplate.<br>This parameter is required when calling ModifyHotWordsTemplate.</p>
    */
    @SerializedName("TemplateId")
    @Expose
    private Long TemplateId;

    /**
    * <p>Template name. This parameter is required when calling CreateHotWordsTemplate.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Hot words and weights, separated by commas.</p>
    */
    @SerializedName("WordList")
    @Expose
    private String WordList;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>Lexicon type. hotword: hot words; term: terminology lexicon.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Terminology library id. This parameter is valid only when type is term.</p>
    */
    @SerializedName("TermBase")
    @Expose
    private String TermBase;

    /**
    * <p>Valid for terminology. Source language.</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>Valid for terminology. Target language.</p>
    */
    @SerializedName("Target")
    @Expose
    private String Target;

    /**
    * <p>Valid for terminology. Indicates whether it is bidirectional.</p>
    */
    @SerializedName("Reversible")
    @Expose
    private Boolean Reversible;

    /**
    * <p>Valid for terminology. Term pair.</p>
    */
    @SerializedName("TermPhrase")
    @Expose
    private TermPhrase [] TermPhrase;

    /**
     * Get <p>Template ID. This parameter is not required when calling CreateHotWordsTemplate.<br>This parameter is required when calling ModifyHotWordsTemplate.</p> 
     * @return TemplateId <p>Template ID. This parameter is not required when calling CreateHotWordsTemplate.<br>This parameter is required when calling ModifyHotWordsTemplate.</p>
     */
    public Long getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set <p>Template ID. This parameter is not required when calling CreateHotWordsTemplate.<br>This parameter is required when calling ModifyHotWordsTemplate.</p>
     * @param TemplateId <p>Template ID. This parameter is not required when calling CreateHotWordsTemplate.<br>This parameter is required when calling ModifyHotWordsTemplate.</p>
     */
    public void setTemplateId(Long TemplateId) {
        this.TemplateId = TemplateId;
    }

    /**
     * Get <p>Template name. This parameter is required when calling CreateHotWordsTemplate.</p> 
     * @return Name <p>Template name. This parameter is required when calling CreateHotWordsTemplate.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Template name. This parameter is required when calling CreateHotWordsTemplate.</p>
     * @param Name <p>Template name. This parameter is required when calling CreateHotWordsTemplate.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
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
     * Get <p>Hot words and weights, separated by commas.</p> 
     * @return WordList <p>Hot words and weights, separated by commas.</p>
     */
    public String getWordList() {
        return this.WordList;
    }

    /**
     * Set <p>Hot words and weights, separated by commas.</p>
     * @param WordList <p>Hot words and weights, separated by commas.</p>
     */
    public void setWordList(String WordList) {
        this.WordList = WordList;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time.</p> 
     * @return UpdateTime <p>Update time.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time.</p>
     * @param UpdateTime <p>Update time.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>Lexicon type. hotword: hot words; term: terminology lexicon.</p> 
     * @return Type <p>Lexicon type. hotword: hot words; term: terminology lexicon.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Lexicon type. hotword: hot words; term: terminology lexicon.</p>
     * @param Type <p>Lexicon type. hotword: hot words; term: terminology lexicon.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Terminology library id. This parameter is valid only when type is term.</p> 
     * @return TermBase <p>Terminology library id. This parameter is valid only when type is term.</p>
     */
    public String getTermBase() {
        return this.TermBase;
    }

    /**
     * Set <p>Terminology library id. This parameter is valid only when type is term.</p>
     * @param TermBase <p>Terminology library id. This parameter is valid only when type is term.</p>
     */
    public void setTermBase(String TermBase) {
        this.TermBase = TermBase;
    }

    /**
     * Get <p>Valid for terminology. Source language.</p> 
     * @return Source <p>Valid for terminology. Source language.</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>Valid for terminology. Source language.</p>
     * @param Source <p>Valid for terminology. Source language.</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>Valid for terminology. Target language.</p> 
     * @return Target <p>Valid for terminology. Target language.</p>
     */
    public String getTarget() {
        return this.Target;
    }

    /**
     * Set <p>Valid for terminology. Target language.</p>
     * @param Target <p>Valid for terminology. Target language.</p>
     */
    public void setTarget(String Target) {
        this.Target = Target;
    }

    /**
     * Get <p>Valid for terminology. Indicates whether it is bidirectional.</p> 
     * @return Reversible <p>Valid for terminology. Indicates whether it is bidirectional.</p>
     */
    public Boolean getReversible() {
        return this.Reversible;
    }

    /**
     * Set <p>Valid for terminology. Indicates whether it is bidirectional.</p>
     * @param Reversible <p>Valid for terminology. Indicates whether it is bidirectional.</p>
     */
    public void setReversible(Boolean Reversible) {
        this.Reversible = Reversible;
    }

    /**
     * Get <p>Valid for terminology. Term pair.</p> 
     * @return TermPhrase <p>Valid for terminology. Term pair.</p>
     */
    public TermPhrase [] getTermPhrase() {
        return this.TermPhrase;
    }

    /**
     * Set <p>Valid for terminology. Term pair.</p>
     * @param TermPhrase <p>Valid for terminology. Term pair.</p>
     */
    public void setTermPhrase(TermPhrase [] TermPhrase) {
        this.TermPhrase = TermPhrase;
    }

    public HotWordsTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public HotWordsTemplate(HotWordsTemplate source) {
        if (source.TemplateId != null) {
            this.TemplateId = new Long(source.TemplateId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.WordList != null) {
            this.WordList = new String(source.WordList);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.TermBase != null) {
            this.TermBase = new String(source.TermBase);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Target != null) {
            this.Target = new String(source.Target);
        }
        if (source.Reversible != null) {
            this.Reversible = new Boolean(source.Reversible);
        }
        if (source.TermPhrase != null) {
            this.TermPhrase = new TermPhrase[source.TermPhrase.length];
            for (int i = 0; i < source.TermPhrase.length; i++) {
                this.TermPhrase[i] = new TermPhrase(source.TermPhrase[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "WordList", this.WordList);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "TermBase", this.TermBase);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Target", this.Target);
        this.setParamSimple(map, prefix + "Reversible", this.Reversible);
        this.setParamArrayObj(map, prefix + "TermPhrase.", this.TermPhrase);

    }
}

