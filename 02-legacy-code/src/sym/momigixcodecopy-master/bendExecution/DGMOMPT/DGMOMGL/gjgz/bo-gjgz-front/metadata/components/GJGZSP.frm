{
  "Header" : {
    "Code" : "GJGZSP",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
    "CertId" : null,
    "Name" : "工具工装审批查看",
    "FileName" : "GJGZSP.frm",
    "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "c943f5cb-5ab9-4fef-8144-2f851f0987eb",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "920f04a1-3bc6-4e05-b9b4-7423b56d9da4",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
      "Code" : "GJGZSP.frm",
      "Name" : "GJGZSP.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "c943f5cb-5ab9-4fef-8144-2f851f0987eb",
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "GJGZSP",
        "code" : "GJGZSP",
        "name" : "工具工装审批查看",
        "caption" : "工具工装审批查看",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-02-20T10:05:22.942Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "card-template",
        "templateId" : "card-template",
        "schemas" : [ {
          "eapiId" : "1194b89e-ff70-4c10-b4e9-9a5a15ade704",
          "eapiCode" : "GJGZSP_frm",
          "eapiName" : "工具工装审批查看_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "voPath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "name" : "工具工装审批查看_frm",
          "id" : "3cb2b3fd-0bb6-4e78-b02a-39a0e7ac20cb",
          "sourceType" : "vo",
          "code" : "GJGZSP_frm",
          "variables" : [ ],
          "entities" : [ {
            "name" : "工具工装出入库表",
            "id" : "46774f7b-95cf-4e65-8d39-0f414830b6e4",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "c75320de-603f-45c4-82f8-685c0b0955d3",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "code" : "ID",
                "label" : "id",
                "originalId" : "c75320de-603f-45c4-82f8-685c0b0955d3",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "d298c45c-62a7-4886-b294-f7b9c60360f8",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "code" : "Version",
                "label" : "version",
                "originalId" : "d298c45c-62a7-4886-b294-f7b9c60360f8",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "申请人",
                "id" : "f6617eb6-4823-4391-a867-3198ecb4a83f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomApplicant",
                "code" : "MomApplicant",
                "label" : "momApplicant",
                "originalId" : "f6617eb6-4823-4391-a867-3198ecb4a83f",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "所属作业组",
                "id" : "9c65e741-18da-48f6-abb4-03daacd49d2a",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomAssignmentGroup",
                "code" : "MomAssignmentGroup",
                "label" : "momAssignmentGroup",
                "originalId" : "9c65e741-18da-48f6-abb4-03daacd49d2a",
                "bindingField" : "momAssignmentGroup",
                "bindingPath" : "momAssignmentGroup"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "单据状态",
                "id" : "5bcaf3f1-4ded-4572-82dc-982474e60433",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "已完成",
                    "value" : "0"
                  }, {
                    "name" : "待出库",
                    "value" : "1"
                  }, {
                    "name" : "借出待还回",
                    "value" : "2"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomDocumentStatus",
                "code" : "MomDocumentStatus",
                "label" : "momDocumentStatus",
                "originalId" : "5bcaf3f1-4ded-4572-82dc-982474e60433",
                "bindingField" : "momDocumentStatus",
                "bindingPath" : "momDocumentStatus"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "单据时间",
                "id" : "c5788ff4-7a5b-4eb7-95c5-b1469d6201ca",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomDocumentTime",
                "code" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "originalId" : "c5788ff4-7a5b-4eb7-95c5-b1469d6201ca",
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "单据类型",
                "id" : "3b7687dc-1e8e-4c5f-99c4-36ddaae971bc",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "入库",
                    "value" : "0"
                  }, {
                    "name" : "出库",
                    "value" : "1"
                  }, {
                    "name" : "借用申请",
                    "value" : "2"
                  }, {
                    "name" : "换新",
                    "value" : "3"
                  }, {
                    "name" : "申请出库",
                    "value" : "4"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomDocumentType",
                "code" : "MomDocumentType",
                "label" : "momDocumentType",
                "originalId" : "3b7687dc-1e8e-4c5f-99c4-36ddaae971bc",
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "经手人",
                "id" : "68bf130f-ea3b-41e7-a0c3-864a15650973",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomHandledBy",
                "code" : "MomHandledBy",
                "label" : "momHandledBy",
                "originalId" : "68bf130f-ea3b-41e7-a0c3-864a15650973",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "单据编号",
                "id" : "c5997129-4200-4118-aff0-2ed72af6ee92",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomNumber",
                "code" : "MomNumber",
                "label" : "momNumber",
                "originalId" : "c5997129-4200-4118-aff0-2ed72af6ee92",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "工序名称",
                "id" : "2dc5a8c5-17b8-4e2c-a6f5-6daebe59059a",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomProcessName",
                "code" : "MomProcessName",
                "label" : "momProcessName",
                "originalId" : "2dc5a8c5-17b8-4e2c-a6f5-6daebe59059a",
                "bindingField" : "momProcessName",
                "bindingPath" : "momProcessName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "出入库仓库(仓库信息 的ID)",
                "id" : "f3b68387-2f14-4b74-ac1a-4f55c533dc26",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWareHouseID",
                "code" : "MomWareHouseID",
                "label" : "momWareHouseID",
                "originalId" : "f3b68387-2f14-4b74-ac1a-4f55c533dc26",
                "bindingField" : "momWareHouseID",
                "bindingPath" : "momWareHouseID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "数据所属车间",
                "id" : "22bfca7d-b230-451b-a3a9-62821167d10c",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "path" : "MomWorkShopId",
                "code" : "MomWorkShopId",
                "label" : "momWorkShopId",
                "originalId" : "22bfca7d-b230-451b-a3a9-62821167d10c",
                "bindingField" : "momWorkShopId",
                "bindingPath" : "momWorkShopId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备注",
                "id" : "613e8729-4081-40ad-ae6a-b56a59f9243e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomNotes",
                "code" : "MomNotes",
                "label" : "momNotes",
                "originalId" : "613e8729-4081-40ad-ae6a-b56a59f9243e",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "发放人",
                "id" : "88bc3b30-7a50-4bed-83c8-cc364223d6ef",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomIssuedBy",
                "code" : "MomIssuedBy",
                "label" : "momIssuedBy",
                "originalId" : "88bc3b30-7a50-4bed-83c8-cc364223d6ef",
                "bindingField" : "momIssuedBy",
                "bindingPath" : "momIssuedBy"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "出入库仓库名称",
                "id" : "ebfc9312-b600-4dd2-8f90-6599d67f107f",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWareHouseName",
                "code" : "MomWareHouseName",
                "label" : "momWareHouseName",
                "originalId" : "ebfc9312-b600-4dd2-8f90-6599d67f107f",
                "bindingField" : "momWareHouseName",
                "bindingPath" : "momWareHouseName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "cc46fc44-e98b-4ef0-aaa8-a3ae929d5661",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "code" : "MomDataState",
                "label" : "momDataState",
                "originalId" : "cc46fc44-e98b-4ef0-aaa8-a3ae929d5661",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "审核人",
                "id" : "3ac10052-f0f4-4e4f-a257-7c622f498681",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomReviewer",
                "code" : "MomReviewer",
                "label" : "momReviewer",
                "originalId" : "3ac10052-f0f4-4e4f-a257-7c622f498681",
                "bindingField" : "momReviewer",
                "bindingPath" : "momReviewer"
              }, {
                "$type" : "ComplexField",
                "name" : "更新信息",
                "id" : "f5512c00-1f4c-4c65-b27e-86246c8e507c",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfoF551",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "f5512c00-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "code" : "CreatedBy",
                    "label" : "createdBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "f5512c00-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "code" : "CreatedOn",
                    "label" : "createdOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "f5512c00-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "code" : "LastChangedBy",
                    "label" : "lastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "f5512c00-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "code" : "LastChangedOn",
                    "label" : "lastChangedOn",
                    "originalId" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit.lastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momCreateEdit.createdById",
                    "bindingField" : "momCreateEdit_CreatedById",
                    "name" : "创建人ID",
                    "id" : "f5512c00-a671-4a90-82ba-273972ffa1ab",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.CreatedById",
                    "label" : "createdById",
                    "originalId" : "cd3da972-a671-4a90-82ba-273972ffa1ab",
                    "code" : "CreatedById"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momCreateEdit.lastChangedById",
                    "bindingField" : "momCreateEdit_LastChangedById",
                    "name" : "最后修改人ID",
                    "id" : "f5512c00-bc80-478d-a669-a4728588686c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit.LastChangedById",
                    "label" : "lastChangedById",
                    "originalId" : "5001a33f-bc80-478d-a669-a4728588686c",
                    "code" : "LastChangedById"
                  } ],
                  "displayName" : "更新信息"
                },
                "path" : "MomCreateEdit",
                "code" : "MomCreateEdit",
                "label" : "momCreateEdit",
                "originalId" : "f5512c00-1f4c-4c65-b27e-86246c8e507c",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "multiLanguage" : false,
                "readonly" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "类型（0：工具工装 1：劳保）",
                "id" : "6b0f77fb-3c0d-4db8-864e-f0b9459988fd",
                "type" : {
                  "$type" : "EnumType",
                  "displayName" : "枚举",
                  "name" : "Enum",
                  "enumValues" : [ {
                    "name" : "工具工装",
                    "value" : "0"
                  }, {
                    "name" : "劳保",
                    "value" : "1"
                  } ],
                  "valueType" : {
                    "$type" : "StringType",
                    "displayName" : "字符串",
                    "length" : 36,
                    "name" : "String"
                  }
                },
                "path" : "MomType",
                "code" : "MomType",
                "label" : "momType",
                "originalId" : "6b0f77fb-3c0d-4db8-864e-f0b9459988fd",
                "bindingField" : "momType",
                "bindingPath" : "momType"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "76abe076-10f5-4490-a001-d3fcef33e579",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillState76ab",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "状态",
                    "id" : "76abe076-0101-468f-ae3f-40c76c0f06b0",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "enumValues" : [ {
                        "name" : "制单",
                        "value" : "Billing"
                      }, {
                        "name" : "提交审批",
                        "value" : "SubmitApproval"
                      }, {
                        "name" : "审批通过",
                        "value" : "Approved"
                      }, {
                        "name" : "审批不通过",
                        "value" : "ApprovalNotPassed"
                      } ],
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      }
                    },
                    "path" : "BillStatus.BillState",
                    "code" : "BillState",
                    "label" : "billState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "code" : "BillStatus",
                "label" : "billStatus",
                "originalId" : "76abe076-10f5-4490-a001-d3fcef33e579",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "e963f84e-9722-4271-8077-9a03b7578c42",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstanceE963",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "流程实例",
                    "id" : "e963f84e-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "code" : "ProcessInstance",
                    "label" : "processInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "code" : "ProcessInstance",
                "label" : "processInstance",
                "originalId" : "e963f84e-9722-4271-8077-9a03b7578c42",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "工具工装出入库明细表",
                "id" : "fb5749f3-0fcc-4679-926a-750f83b7e236",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "name" : "ID",
                    "id" : "21413ac9-ccf9-4ae5-80c6-d0b4a9f3e3cf",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ID",
                    "code" : "ID",
                    "label" : "id",
                    "originalId" : "21413ac9-ccf9-4ae5-80c6-d0b4a9f3e3cf",
                    "bindingField" : "id",
                    "bindingPath" : "id"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "版本",
                    "id" : "f32608f8-7ff5-457d-9adb-db2608703442",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "Version",
                    "code" : "Version",
                    "label" : "version",
                    "originalId" : "f32608f8-7ff5-457d-9adb-db2608703442",
                    "bindingField" : "version",
                    "bindingPath" : "version"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "基础数据ID",
                    "id" : "c5415beb-692f-4b2d-95e8-f6413e33ff4b",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "基础数据ID",
                        "id" : "9c3a08e8-1d47-4993-b5da-b5e345e35cbb",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId",
                        "originalId" : "9c3a08e8-1d47-4993-b5da-b5e345e35cbb",
                        "label" : "momToolinaId",
                        "code" : "MomToolinaId",
                        "bindingPath" : "momToolinaId.momToolinaId",
                        "bindingField" : "momToolinaId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "8802c169-0d81-443d-9348-7e64e3fea155",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_ID",
                        "originalId" : "8802c169-0d81-443d-9348-7e64e3fea155",
                        "label" : "momToolinaId_ID",
                        "code" : "ID",
                        "bindingPath" : "momToolinaId.momToolinaId_ID",
                        "bindingField" : "momToolinaId_MomToolinaId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料编码/图号",
                        "id" : "d71bc940-f3f2-4b34-bc0f-97acc4bc7eb7",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                        "originalId" : "d71bc940-f3f2-4b34-bc0f-97acc4bc7eb7",
                        "label" : "momToolinaId_MomMaterialCode",
                        "code" : "MomMaterialCode",
                        "bindingPath" : "momToolinaId.momToolinaId_MomMaterialCode",
                        "bindingField" : "momToolinaId_MomToolinaId_MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料名称",
                        "id" : "34dc43b8-1db9-4ae4-a038-0ca2bc7894b8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomMaterialName",
                        "originalId" : "34dc43b8-1db9-4ae4-a038-0ca2bc7894b8",
                        "label" : "momToolinaId_MomMaterialName",
                        "code" : "MomMaterialName",
                        "bindingPath" : "momToolinaId.momToolinaId_MomMaterialName",
                        "bindingField" : "momToolinaId_MomToolinaId_MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "物料类型",
                        "id" : "f4aabe0d-8a04-4315-836c-97291176f093",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomMaterialType",
                        "originalId" : "f4aabe0d-8a04-4315-836c-97291176f093",
                        "label" : "momToolinaId_MomMaterialType",
                        "code" : "MomMaterialType",
                        "bindingPath" : "momToolinaId.momToolinaId_MomMaterialType",
                        "bindingField" : "momToolinaId_MomToolinaId_MomMaterialType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "型号",
                        "id" : "2162e35b-684b-409a-9ca7-b1fb26bc5155",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomModelNumber",
                        "originalId" : "2162e35b-684b-409a-9ca7-b1fb26bc5155",
                        "label" : "momToolinaId_MomModelNumber",
                        "code" : "MomModelNumber",
                        "bindingPath" : "momToolinaId.momToolinaId_MomModelNumber",
                        "bindingField" : "momToolinaId_MomToolinaId_MomModelNumber"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "规格",
                        "id" : "d6857d8e-e195-4e12-9642-4d0d907c47e1",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 100,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomSpecification",
                        "originalId" : "d6857d8e-e195-4e12-9642-4d0d907c47e1",
                        "label" : "momToolinaId_MomSpecification",
                        "code" : "MomSpecification",
                        "bindingPath" : "momToolinaId.momToolinaId_MomSpecification",
                        "bindingField" : "momToolinaId_MomToolinaId_MomSpecification"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "分类",
                        "id" : "500fc48f-ca56-4134-9447-9838fe8ed23d",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomType",
                        "originalId" : "500fc48f-ca56-4134-9447-9838fe8ed23d",
                        "label" : "momToolinaId_MomType",
                        "code" : "MomType",
                        "bindingPath" : "momToolinaId.momToolinaId_MomType",
                        "bindingField" : "momToolinaId_MomToolinaId_MomType"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "单位",
                        "id" : "17e96ad9-0f3a-47c0-ac5b-c9defd8df7d0",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomUnit",
                        "originalId" : "17e96ad9-0f3a-47c0-ac5b-c9defd8df7d0",
                        "label" : "momToolinaId_MomUnit",
                        "code" : "MomUnit",
                        "bindingPath" : "momToolinaId.momToolinaId_MomUnit",
                        "bindingField" : "momToolinaId_MomToolinaId_MomUnit"
                      } ],
                      "entities" : [ ],
                      "primary" : "momToolinaId",
                      "displayName" : "工具工装基础信息表",
                      "name" : "DGMOMGLSYMGJGZJCXXB9c3a"
                    },
                    "path" : "MomToolinaId",
                    "code" : "MomToolinaId",
                    "label" : "momToolinaId",
                    "originalId" : "c5415beb-692f-4b2d-95e8-f6413e33ff4b",
                    "bindingField" : "momToolinaId",
                    "bindingPath" : "momToolinaId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "数量",
                    "id" : "c054a830-9267-4e9c-8dd3-9a5da9b6e57b",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomNumber",
                    "code" : "MomNumber",
                    "label" : "momNumber",
                    "originalId" : "c054a830-9267-4e9c-8dd3-9a5da9b6e57b",
                    "bindingField" : "momNumber",
                    "bindingPath" : "momNumber"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "库区ID",
                    "id" : "c0ae8fce-b598-45fb-a895-6b453cfbbd3a",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库区ID",
                        "id" : "3e481582-2160-4cba-b35c-44bdc1ecd453",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId",
                        "originalId" : "3e481582-2160-4cba-b35c-44bdc1ecd453",
                        "label" : "momReservoirAreaId",
                        "code" : "MomReservoirAreaId",
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                        "bindingField" : "momReservoirAreaId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "eb826a7e-16f4-414a-bfc5-7ad6f8f48855",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                        "originalId" : "eb826a7e-16f4-414a-bfc5-7ad6f8f48855",
                        "label" : "momReservoirAreaId_ID",
                        "code" : "ID",
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_ID",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库区编码",
                        "id" : "a77bd2f2-2aa9-4a3f-981f-6654c225996b",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 30,
                          "name" : "String"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                        "originalId" : "a77bd2f2-2aa9-4a3f-981f-6654c225996b",
                        "label" : "momReservoirAreaId_MomReservoirAreaCode",
                        "code" : "MomReservoirAreaCode",
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库区名称",
                        "id" : "cb328c3d-4246-4634-942b-e83aeaae4201",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                        "originalId" : "cb328c3d-4246-4634-942b-e83aeaae4201",
                        "label" : "momReservoirAreaId_MomReservoirAreaName",
                        "code" : "MomReservoirAreaName",
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "库区类型",
                        "id" : "28969d68-141f-4c86-9abc-56d1af130bff",
                        "type" : {
                          "$type" : "EnumType",
                          "displayName" : "枚举",
                          "name" : "Enum",
                          "valueType" : {
                            "$type" : "StringType",
                            "displayName" : "字符串",
                            "length" : 36,
                            "name" : "String"
                          },
                          "enumValues" : [ {
                            "name" : "普通存储",
                            "value" : "0"
                          }, {
                            "name" : "烘焙存储",
                            "value" : "1"
                          }, {
                            "name" : "在制品存储",
                            "value" : "2"
                          }, {
                            "name" : "超期检修存储",
                            "value" : "3"
                          }, {
                            "name" : "报废存储",
                            "value" : "4"
                          } ]
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                        "originalId" : "28969d68-141f-4c86-9abc-56d1af130bff",
                        "label" : "momReservoirAreaId_MomReservoirAreaType",
                        "code" : "MomReservoirAreaType",
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType"
                      } ],
                      "entities" : [ ],
                      "primary" : "momReservoirAreaId",
                      "displayName" : "库区信息",
                      "name" : "DGMOMGLLJJCKGLKQXX3e48"
                    },
                    "path" : "MomReservoirAreaId",
                    "code" : "MomReservoirAreaId",
                    "label" : "momReservoirAreaId",
                    "originalId" : "c0ae8fce-b598-45fb-a895-6b453cfbbd3a",
                    "bindingField" : "momReservoirAreaId",
                    "bindingPath" : "momReservoirAreaId"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "货位ID",
                    "id" : "dcc2b23e-cdae-44dd-b653-321e5de661f2",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "货位ID",
                        "id" : "d05cfbcc-792f-4f93-83c3-cedbc3b8cc15",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomGoodSalLocationId.MomGoodSalLocationId",
                        "originalId" : "d05cfbcc-792f-4f93-83c3-cedbc3b8cc15",
                        "label" : "momGoodSalLocationId",
                        "code" : "MomGoodSalLocationId",
                        "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId",
                        "bindingField" : "momGoodSalLocationId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "bf90ff8e-1d59-4221-a64b-bef8602700a8",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomGoodSalLocationId.MomGoodSalLocationId_ID",
                        "originalId" : "bf90ff8e-1d59-4221-a64b-bef8602700a8",
                        "label" : "momGoodSalLocationId_ID",
                        "code" : "ID",
                        "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_ID",
                        "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_ID"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "货位",
                        "id" : "3bb34195-2ea4-43e6-951c-492ab572db06",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 99,
                          "name" : "String"
                        },
                        "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
                        "originalId" : "3bb34195-2ea4-43e6-951c-492ab572db06",
                        "label" : "momGoodSalLocationId_MomGoodsAllocation",
                        "code" : "MomGoodsAllocation",
                        "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation",
                        "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation"
                      } ],
                      "entities" : [ ],
                      "primary" : "momGoodSalLocationId",
                      "displayName" : "货位信息",
                      "name" : "DGMOMGLLJJCKGLHWXXD05c"
                    },
                    "path" : "MomGoodSalLocationId",
                    "code" : "MomGoodSalLocationId",
                    "label" : "momGoodSalLocationId",
                    "originalId" : "dcc2b23e-cdae-44dd-b653-321e5de661f2",
                    "bindingField" : "momGoodSalLocationId",
                    "bindingPath" : "momGoodSalLocationId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "借出还回数",
                    "id" : "ee53ab71-e66d-4b0e-9735-1806ac3defb7",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomLendReturnNumber",
                    "code" : "MomLendReturnNumber",
                    "label" : "momLendReturnNumber",
                    "originalId" : "ee53ab71-e66d-4b0e-9735-1806ac3defb7",
                    "bindingField" : "momLendReturnNumber",
                    "bindingPath" : "momLendReturnNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "预计还回时间",
                    "id" : "1eb4f5b2-aa33-4e4f-b593-a21703f9476b",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomReturnTime",
                    "code" : "MomReturnTime",
                    "label" : "momReturnTime",
                    "originalId" : "1eb4f5b2-aa33-4e4f-b593-a21703f9476b",
                    "bindingField" : "momReturnTime",
                    "bindingPath" : "momReturnTime"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "报废数量",
                    "id" : "13af9698-f141-4435-8c18-d9ed6d48e571",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomScrapQuantity",
                    "code" : "MomScrapQuantity",
                    "label" : "momScrapQuantity",
                    "originalId" : "13af9698-f141-4435-8c18-d9ed6d48e571",
                    "bindingField" : "momScrapQuantity",
                    "bindingPath" : "momScrapQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "备注",
                    "id" : "f158b8f2-d925-47a0-8273-cda405b2a24b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "MomNotes",
                    "code" : "MomNotes",
                    "label" : "momNotes",
                    "originalId" : "f158b8f2-d925-47a0-8273-cda405b2a24b",
                    "bindingField" : "momNotes",
                    "bindingPath" : "momNotes"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "name" : "数据状态（0：有效 1：无效）",
                    "id" : "334d6cd2-3709-4e50-8922-68fa7b87c931",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "code" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "334d6cd2-3709-4e50-8922-68fa7b87c931",
                    "bindingField" : "momDataState",
                    "bindingPath" : "momDataState"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "1f42b9f3-e8af-4140-b251-9c3bcc402a7e",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit_CreatedBy",
                    "code" : "MomCreateEdit_CreatedBy",
                    "label" : "momCreateEdit_CreatedBy",
                    "originalId" : "1f42b9f3-e8af-4140-b251-9c3bcc402a7e",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit_CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "47b23732-b581-49d5-ab43-dd10b9197cd3",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit_CreatedOn",
                    "code" : "MomCreateEdit_CreatedOn",
                    "label" : "momCreateEdit_CreatedOn",
                    "originalId" : "47b23732-b581-49d5-ab43-dd10b9197cd3",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit_CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "5efb5a81-a284-4ee9-9bc2-2b9cb87c2c32",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit_LastChangedBy",
                    "code" : "MomCreateEdit_LastChangedBy",
                    "label" : "momCreateEdit_LastChangedBy",
                    "originalId" : "5efb5a81-a284-4ee9-9bc2-2b9cb87c2c32",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit_LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "5f01e87c-b46b-4f49-9d70-bf1e4843f659",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit_LastChangedOn",
                    "code" : "MomCreateEdit_LastChangedOn",
                    "label" : "momCreateEdit_LastChangedOn",
                    "originalId" : "5f01e87c-b46b-4f49-9d70-bf1e4843f659",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "bindingPath" : "momCreateEdit_LastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "报废时间",
                    "id" : "18e7d6c5-23b4-495d-b49f-0adf29f07db2",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomScrapTime",
                    "code" : "MomScrapTime",
                    "label" : "momScrapTime",
                    "originalId" : "18e7d6c5-23b4-495d-b49f-0adf29f07db2",
                    "bindingField" : "momScrapTime",
                    "bindingPath" : "momScrapTime"
                  }, {
                    "$type" : "ComplexField",
                    "name" : "工具库存表ID",
                    "id" : "ec2acebd-9911-4ede-b601-f64257019dbf",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "工具库存表ID",
                        "id" : "9f32dd8a-b313-4180-b09f-7a0d8fa03ee7",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomGJKCId.MomGJKCId",
                        "originalId" : "9f32dd8a-b313-4180-b09f-7a0d8fa03ee7",
                        "label" : "momGJKCId",
                        "code" : "MomGJKCId",
                        "bindingPath" : "momGJKCId.momGJKCId",
                        "bindingField" : "momGJKCId"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "实物库存",
                        "id" : "15e929fd-f318-426f-9927-56f666f77a43",
                        "type" : {
                          "$type" : "NumericType",
                          "displayName" : "数字",
                          "length" : 18,
                          "name" : "Number",
                          "precision" : 2
                        },
                        "path" : "MomGJKCId.MomGJKCId_MomPhysicalInventory",
                        "originalId" : "15e929fd-f318-426f-9927-56f666f77a43",
                        "label" : "momGJKCId_MomPhysicalInventory",
                        "code" : "MomPhysicalInventory",
                        "bindingPath" : "momGJKCId.momGJKCId_MomPhysicalInventory",
                        "bindingField" : "momGJKCId_MomGJKCId_MomPhysicalInventory"
                      }, {
                        "$type" : "SimpleField",
                        "defaultValue" : "",
                        "multiLanguage" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "readonly" : false,
                        "require" : false,
                        "name" : "主键",
                        "id" : "cd5dc9e4-967e-4698-aaf7-e302ea3eee08",
                        "type" : {
                          "$type" : "StringType",
                          "displayName" : "字符串",
                          "length" : 36,
                          "name" : "String"
                        },
                        "path" : "MomGJKCId.MomGJKCId_ID",
                        "originalId" : "cd5dc9e4-967e-4698-aaf7-e302ea3eee08",
                        "label" : "momGJKCId_ID",
                        "code" : "ID",
                        "bindingPath" : "momGJKCId.momGJKCId_ID",
                        "bindingField" : "momGJKCId_MomGJKCId_ID"
                      } ],
                      "entities" : [ ],
                      "primary" : "momGJKCId",
                      "displayName" : "工具工装库存表",
                      "name" : "DGMOMGLSYMGJGZKCB9f32"
                    },
                    "path" : "MomGJKCId",
                    "code" : "MomGJKCId",
                    "label" : "momGJKCId",
                    "originalId" : "ec2acebd-9911-4ede-b601-f64257019dbf",
                    "bindingField" : "momGJKCId",
                    "bindingPath" : "momGJKCId"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "工具工装出入库主表ID",
                    "id" : "5683f30d-4e04-46a1-aebf-d84b4bebda9c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ParentID",
                    "code" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "5683f30d-4e04-46a1-aebf-d84b4bebda9c",
                    "bindingField" : "parentID",
                    "bindingPath" : "parentID"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "发放状态",
                    "id" : "b43bf692-6899-4d4e-b25b-ba02f0bcfefd",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "未发放",
                        "value" : "0"
                      }, {
                        "name" : "部分发放",
                        "value" : "1"
                      }, {
                        "name" : "已发放",
                        "value" : "2"
                      } ]
                    },
                    "path" : "MomDistributionStatus",
                    "code" : "MomDistributionStatus",
                    "label" : "momDistributionStatus",
                    "originalId" : "b43bf692-6899-4d4e-b25b-ba02f0bcfefd",
                    "bindingField" : "momDistributionStatus",
                    "bindingPath" : "momDistributionStatus"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "发放数量",
                    "id" : "aa6ac8c2-86e6-4c1a-b75f-defca3d138a9",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomDistributionNumber",
                    "code" : "MomDistributionNumber",
                    "label" : "momDistributionNumber",
                    "originalId" : "aa6ac8c2-86e6-4c1a-b75f-defca3d138a9",
                    "bindingField" : "momDistributionNumber",
                    "bindingPath" : "momDistributionNumber"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "申领原因",
                    "id" : "ee2c5272-5980-4f89-aef0-ee7618c88937",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 1000,
                      "name" : "String"
                    },
                    "path" : "MomApplicationReason",
                    "code" : "MomApplicationReason",
                    "label" : "momApplicationReason",
                    "originalId" : "ee2c5272-5980-4f89-aef0-ee7618c88937",
                    "bindingField" : "momApplicationReason",
                    "bindingPath" : "momApplicationReason"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "申领班组（出库班组）",
                    "id" : "061d134a-f298-41aa-ae4e-7d0b988b358b",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomAssignmentGroup",
                    "code" : "MomAssignmentGroup",
                    "label" : "momAssignmentGroup",
                    "originalId" : "061d134a-f298-41aa-ae4e-7d0b988b358b",
                    "bindingField" : "momAssignmentGroup",
                    "bindingPath" : "momAssignmentGroup"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "申请人（出库人员）",
                    "id" : "fb580753-4926-4ef5-9fde-8559c4f07d2c",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 100,
                      "name" : "String"
                    },
                    "path" : "MomApplicant",
                    "code" : "MomApplicant",
                    "label" : "momApplicant",
                    "originalId" : "fb580753-4926-4ef5-9fde-8559c4f07d2c",
                    "bindingField" : "momApplicant",
                    "bindingPath" : "momApplicant"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "更换还回状态",
                    "id" : "05711f2e-9e14-4e10-b66f-705da4d80d3e",
                    "type" : {
                      "$type" : "EnumType",
                      "displayName" : "枚举",
                      "name" : "Enum",
                      "valueType" : {
                        "$type" : "StringType",
                        "displayName" : "字符串",
                        "length" : 36,
                        "name" : "String"
                      },
                      "enumValues" : [ {
                        "name" : "待归还",
                        "value" : "0"
                      }, {
                        "name" : "部分归还",
                        "value" : "1"
                      }, {
                        "name" : "已归还",
                        "value" : "2"
                      } ]
                    },
                    "path" : "MomReplaceReturnState",
                    "code" : "MomReplaceReturnState",
                    "label" : "momReplaceReturnState",
                    "originalId" : "05711f2e-9e14-4e10-b66f-705da4d80d3e",
                    "bindingField" : "momReplaceReturnState",
                    "bindingPath" : "momReplaceReturnState"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "multiLanguage" : false,
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "name" : "已更换数量",
                    "id" : "4ae90b19-d345-485a-a63d-c655d0ef84e8",
                    "type" : {
                      "$type" : "NumericType",
                      "displayName" : "数字",
                      "length" : 18,
                      "name" : "Number",
                      "precision" : 2
                    },
                    "path" : "MomReplaceNumber",
                    "code" : "MomReplaceNumber",
                    "label" : "momReplaceNumber",
                    "originalId" : "4ae90b19-d345-485a-a63d-c655d0ef84e8",
                    "bindingField" : "momReplaceNumber",
                    "bindingPath" : "momReplaceNumber"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momGJKCMXId",
                    "bindingField" : "momGJKCMXId",
                    "name" : "工具工装库存明细id",
                    "id" : "e566a83a-ff3d-440a-8923-195b31a5660c",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGJKCMXId",
                    "label" : "momGJKCMXId",
                    "originalId" : "e566a83a-ff3d-440a-8923-195b31a5660c",
                    "code" : "MomGJKCMXId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momActualFFKcMxId",
                    "bindingField" : "momActualFFKcMxId",
                    "name" : "实际发放的库存明细id",
                    "id" : "c3c9fed4-330d-4924-b2f1-fd9a266bcf07",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomActualFFKcMxId",
                    "label" : "momActualFFKcMxId",
                    "originalId" : "c3c9fed4-330d-4924-b2f1-fd9a266bcf07",
                    "code" : "MomActualFFKcMxId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "bindingPath" : "momBorrowingStatus",
                    "bindingField" : "momBorrowingStatus",
                    "name" : "借用状态",
                    "id" : "aaccef06-dca2-4892-80d0-fdbb32904d4c",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "null",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "长借",
                        "value" : "1"
                      }, {
                        "disabled" : false,
                        "name" : "临借",
                        "value" : "2"
                      } ],
                      "name" : "Enum",
                      "displayName" : "枚举",
                      "valueType" : {
                        "$type" : "StringType",
                        "length" : 36,
                        "name" : "String",
                        "displayName" : "字符串"
                      }
                    },
                    "path" : "MomBorrowingStatus",
                    "label" : "momBorrowingStatus",
                    "originalId" : "aaccef06-dca2-4892-80d0-fdbb32904d4c",
                    "code" : "MomBorrowingStatus"
                  } ],
                  "primary" : "id",
                  "entities" : [ ],
                  "displayName" : "工具工装出入库明细表",
                  "name" : "DGMOMGLSYMGJGZCRKMXB"
                },
                "code" : "DGMOMGLSYMGJGZCRKMXB",
                "label" : "dgmomglsymgjgzcrkmxbs"
              } ],
              "displayName" : "工具工装出入库表",
              "name" : "DGMOMGLSYMGJGZCRKB"
            },
            "code" : "DGMOMGLSYMGJGZCRKB",
            "label" : "dgmomglsymgjgzcrkbs"
          } ],
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GJGZSP_frm",
          "extendProperties" : {
            "enableStdTimeFormat" : true
          }
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GJGZSP_state_machine",
          "name" : "工具工装审批查看_frm",
          "uri" : "68f9c40b-5d7e-48b4-a709-728f71c11c72",
          "code" : "GJGZSP_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工具工装出入库表",
          "fields" : [ ],
          "stateMachine" : "GJGZSP_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "code" : "Load1",
            "name" : "执行加载页面后初始方法",
            "params" : [ {
              "name" : "action",
              "shownName" : "初始方法",
              "value" : "{UISTATE~/#{root-component}/action}"
            } ],
            "handlerName" : "Load",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "code" : "LoadAndAdd1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "LoadAndAdd",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "code" : "LoadAndView1",
            "name" : "查看一条数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待查看数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "LoadAndView",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "code" : "LoadAndEdit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待编辑数据的标识",
              "value" : "{UISTATE~/#{root-component}/id}"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "LoadAndEdit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "code" : "Add1",
            "name" : "新增一条数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Create"
            } ],
            "handlerName" : "Add",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "code" : "Edit1",
            "name" : "编辑当前数据",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Edit"
            } ],
            "handlerName" : "Edit",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "code" : "Save1",
            "name" : "保存变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Save",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "code" : "Cancel1",
            "name" : "取消变更",
            "params" : [ {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "Cancel",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "code" : "ChangeItem1",
            "name" : "切换上一条或下一条1",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "prev"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "code" : "ChangeItem2",
            "name" : "切换上一条或下一条2",
            "params" : [ {
              "name" : "id",
              "shownName" : "当前数据标识",
              "value" : "{DATA~/#{root-component}/id}"
            }, {
              "name" : "type",
              "shownName" : "切换类型(prev|next)",
              "value" : "next"
            }, {
              "name" : "transitionAction",
              "shownName" : "状态机动作",
              "value" : "Cancel"
            } ],
            "handlerName" : "ChangeItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{basic-form-component}/id}"
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "84bc3cd1-76a6-4740-b20f-9a5b8ce880b9"
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : ""
            } ],
            "handlerName" : "submitWithBizDefKey",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          }, {
            "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "code" : "cancelSubmitWithDataId1",
            "name" : "取消提交",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{basic-form-component}/id}"
            }, {
              "name" : "bizDefKey",
              "shownName" : "流程分类id",
              "value" : "84bc3cd1-76a6-4740-b20f-9a5b8ce880b9"
            }, {
              "name" : "action",
              "shownName" : "迁移动作（可选）",
              "value" : ""
            } ],
            "handlerName" : "cancelSubmitWithDataId",
            "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
            "isInvalid" : false,
            "isNewGenerated" : false,
            "targetComponent" : "root-component"
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "basic-form-viewmodel",
          "code" : "basic-form-viewmodel",
          "name" : "工具工装出入库表",
          "fields" : [ {
            "type" : "Form",
            "id" : "c5788ff4-7a5b-4eb7-95c5-b1469d6201ca",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "68bf130f-ea3b-41e7-a0c3-864a15650973",
            "fieldName" : "momHandledBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c5997129-4200-4118-aff0-2ed72af6ee92",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "serviceRefs" : [ ],
          "commands" : [ ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "enableValidation" : true
        }, {
          "id" : "dgmomglsymgjgzcrkmxb-component-viewmodel",
          "code" : "dgmomglsymgjgzcrkmxb-component-viewmodel",
          "name" : "工具工装出入库明细表",
          "fields" : [ {
            "type" : "Form",
            "id" : "b43bf692-6899-4d4e-b25b-ba02f0bcfefd",
            "fieldName" : "momDistributionStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "aa6ac8c2-86e6-4c1a-b75f-defca3d138a9",
            "fieldName" : "momDistributionNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "061d134a-f298-41aa-ae4e-7d0b988b358b",
            "fieldName" : "momAssignmentGroup",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "申领班组",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "fb580753-4926-4ef5-9fde-8559c4f07d2c",
            "fieldName" : "momApplicant",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur",
            "fieldSchema" : {
              "name" : "申请人",
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d71bc940-f3f2-4b34-bc0f-97acc4bc7eb7",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialCode",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "34dc43b8-1db9-4ae4-a038-0ca2bc7894b8",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialName",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "f4aabe0d-8a04-4315-836c-97291176f093",
            "fieldName" : "momToolinaId_MomToolinaId_MomMaterialType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "2162e35b-684b-409a-9ca7-b1fb26bc5155",
            "fieldName" : "momToolinaId_MomToolinaId_MomModelNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "d6857d8e-e195-4e12-9642-4d0d907c47e1",
            "fieldName" : "momToolinaId_MomToolinaId_MomSpecification",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "500fc48f-ca56-4134-9447-9838fe8ed23d",
            "fieldName" : "momToolinaId_MomToolinaId_MomType",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "17e96ad9-0f3a-47c0-ac5b-c9defd8df7d0",
            "fieldName" : "momToolinaId_MomToolinaId_MomUnit",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "c054a830-9267-4e9c-8dd3-9a5da9b6e57b",
            "fieldName" : "momNumber",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          }, {
            "type" : "Form",
            "id" : "15e929fd-f318-426f-9927-56f666f77a43",
            "fieldName" : "momGJKCId_MomGJKCId_MomPhysicalInventory",
            "groupId" : "",
            "groupName" : "",
            "valueChanging" : "",
            "valueChanged" : "",
            "updateOn" : "blur",
            "fieldSchema" : {
              "readonly" : true
            }
          } ],
          "states" : [ ],
          "bindTo" : "/dgmomglsymgjgzcrkmxbs",
          "parent" : "root-viewmodel",
          "commands" : [ {
            "id" : "d9333153-fdd8-477c-adab-64f8724f60aa",
            "code" : "dgmomglsymgjgzcrkmxbAddItem1",
            "name" : "增加一条子表数据",
            "params" : [ ],
            "handlerName" : "AddItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "47e02981-49e9-4aa5-89ee-534bad5df5f3",
            "code" : "dgmomglsymgjgzcrkmxbRemoveItem1",
            "name" : "删除一条子表数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除子表数据的标识",
              "value" : "{DATA~/#{dgmomglsymgjgzcrkmxb-component}/dgmomglsymgjgzcrkmxbs/id}"
            } ],
            "handlerName" : "RemoveItem",
            "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "serviceRefs" : [ ],
          "enableValidation" : true,
          "allowEmpty" : true,
          "pagination" : {
            "enable" : false
          }
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "viewModel" : "root-viewmodel",
          "componentType" : "Frame",
          "onInit" : "Load1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-card f-page-is-mainsubcard"
            },
            "size" : null,
            "contents" : [ {
              "id" : "page-header",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-header"
              },
              "size" : null,
              "contents" : [ {
                "id" : "header-nav",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-page-header-base"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "header-title-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-title"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "page-header-title",
                    "type" : "HtmlTemplate",
                    "html" : "<span class=\"f-title-icon f-text-orna-bill\"><i class=\"f-icon f-icon-page-title-record\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工具工装审批查看'}}</h4><div class=\"f-title-pagination\"><span class=\"f-icon f-icon-arrow-w\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem1()\"></span><span class=\"f-icon f-icon-arrow-e\" [ngClass]=\"{'f-state-disabled':!viewModel.stateMachine['canEdit']}\" (click)=\"viewModel.stateMachine['canEdit']&&viewModel.ChangeItem2()\"></span></div>"
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                }, {
                  "id" : "page-header-toolbar",
                  "type" : "ToolBar",
                  "appearance" : {
                    "class" : "col-7 f-toolbar"
                  },
                  "size" : null,
                  "items" : [ {
                    "id" : "button-add",
                    "type" : "ToolBarItem",
                    "text" : "新增",
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
                    "visible" : true,
                    "click" : "Add1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-edit",
                    "type" : "ToolBarItem",
                    "text" : "编辑",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-save",
                    "type" : "ToolBarItem",
                    "text" : "保存",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canSave']",
                    "visible" : true,
                    "click" : "Save1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel",
                    "type" : "ToolBarItem",
                    "text" : "取消",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancel']",
                    "visible" : true,
                    "click" : "Cancel1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canApprove']",
                    "text" : "提交审批",
                    "visible" : true,
                    "click" : "submitWithBizDefKey1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-cancel-approve",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canCancelApprove']",
                    "text" : "取消提交审批",
                    "visible" : true,
                    "click" : "cancelSubmitWithDataId1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  } ],
                  "visible" : false,
                  "buttonSize" : "default",
                  "popDirection" : "default"
                } ],
                "visible" : true,
                "isScrollspyContainer" : false,
                "isLikeCardContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            }, {
              "id" : "main-container",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "like-card-container",
                "type" : "ContentContainer",
                "appearance" : {
                  "class" : "f-struct-like-card"
                },
                "size" : null,
                "contents" : [ {
                  "id" : "basic-form-component-ref",
                  "type" : "ComponentRef",
                  "component" : "basic-form-component",
                  "visible" : true
                }, {
                  "id" : "detail-container",
                  "type" : "ContentContainer",
                  "appearance" : {
                    "class" : "f-struct-wrapper"
                  },
                  "size" : null,
                  "contents" : [ {
                    "id" : "detail-section",
                    "type" : "Section",
                    "appearance" : {
                      "class" : "f-section-tabs f-section-in-mainsubcard"
                    },
                    "visible" : true,
                    "mainTitle" : "",
                    "subTitle" : "",
                    "headerClass" : "",
                    "titleClass" : "",
                    "extendedHeaderAreaClass" : "",
                    "toolbarClass" : "",
                    "extendedAreaClass" : "",
                    "contentTemplateClass" : "",
                    "fill" : false,
                    "expanded" : true,
                    "enableMaximize" : false,
                    "enableAccordion" : true,
                    "accordionMode" : "default",
                    "showHeader" : false,
                    "headerTemplate" : "",
                    "titleTemplate" : "",
                    "extendedHeaderAreaTemplate" : "",
                    "toolbarTemplate" : "",
                    "extendedAreaTemplate" : "",
                    "contents" : [ {
                      "id" : "detail-tab",
                      "type" : "Tab",
                      "controlSource" : "Farris",
                      "appearance" : {
                        "class" : "f-component-tabs f-tabs-has-grid"
                      },
                      "selected" : "dgmomglsymgjgzcrkmxb-tab-page",
                      "size" : null,
                      "position" : "top",
                      "contents" : [ {
                        "id" : "dgmomglsymgjgzcrkmxb-tab-page",
                        "type" : "TabPage",
                        "controlSource" : "Farris",
                        "title" : "工具工装出入库明细表",
                        "appearance" : {
                          "class" : "",
                          "style" : ""
                        },
                        "size" : {
                          "width" : 200
                        },
                        "removeable" : false,
                        "headerTemplate" : null,
                        "contents" : [ {
                          "id" : "dgmomglsymgjgzcrkmxb-component-ref",
                          "type" : "ComponentRef",
                          "component" : "dgmomglsymgjgzcrkmxb-component",
                          "visible" : true
                        } ],
                        "toolbar" : {
                          "id" : "dgmomglsymgjgzcrkmxb-tab-toolbar",
                          "type" : "TabToolbar",
                          "position" : "inHead",
                          "contents" : [ {
                            "id" : "dgmomglsymgjgzcrkmxbAddButton",
                            "type" : "TabToolbarItem",
                            "title" : "新增",
                            "disable" : "!viewModel.stateMachine['canAddDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomglsymgjgzcrkmxb-component-viewmodel.dgmomglsymgjgzcrkmxbAddItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          }, {
                            "id" : "dgmomglsymgjgzcrkmxbRemoveButton",
                            "type" : "TabToolbarItem",
                            "title" : "删除",
                            "disable" : "!viewModel.stateMachine['canRemoveDetail']",
                            "appearance" : {
                              "class" : "btn btn-secondary f-btn-ml"
                            },
                            "visible" : false,
                            "click" : "root-viewmodel.dgmomglsymgjgzcrkmxb-component-viewmodel.dgmomglsymgjgzcrkmxbRemoveItem1",
                            "visibleControlledByRules" : true,
                            "disableControlledByRules" : true,
                            "items" : [ ],
                            "split" : false
                          } ]
                        },
                        "visible" : true
                      } ],
                      "tabChange" : null,
                      "tabRemove" : null,
                      "contentFill" : false,
                      "autoTitleWidth" : false,
                      "titleWidth" : 0,
                      "titleLength" : 7,
                      "visible" : true,
                      "beforeSelect" : null,
                      "currentTabPageInDesignerView" : "dgmomglsymgjgzcrkmxb-tab-page"
                    } ],
                    "isScrollSpyItem" : false,
                    "toolbar" : {
                      "id" : "detail-section-toolbar",
                      "type" : "SectionToolbar",
                      "position" : "inHead",
                      "contents" : [ ]
                    }
                  } ],
                  "visible" : true,
                  "isScrollspyContainer" : false,
                  "isLikeCardContainer" : false
                } ],
                "visible" : true,
                "draggable" : false,
                "isLikeCardContainer" : true,
                "isScrollspyContainer" : false
              } ],
              "visible" : true,
              "isScrollspyContainer" : false,
              "isLikeCardContainer" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "appearance" : null,
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "basic-form-component",
          "type" : "Component",
          "viewModel" : "basic-form-viewmodel",
          "componentType" : "form-col-4",
          "appearance" : {
            "class" : "f-struct-wrapper"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "basic-form-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-form f-section-in-mainsubcard"
            },
            "visible" : true,
            "mainTitle" : "基本信息",
            "subTitle" : "",
            "headerClass" : "",
            "titleClass" : "",
            "extendedHeaderAreaClass" : "",
            "toolbarClass" : "",
            "extendedAreaClass" : "",
            "contentTemplateClass" : "",
            "fill" : false,
            "expanded" : true,
            "enableMaximize" : false,
            "enableAccordion" : true,
            "accordionMode" : "default",
            "showHeader" : true,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "basic-form-layout",
              "type" : "Form",
              "appearance" : {
                "class" : "f-form-layout farris-form farris-form-controls-inline"
              },
              "size" : null,
              "contents" : [ {
                "id" : "momNumber_c5997129_efn3",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "单据编号",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "c5997129-4200-4118-aff0-2ed72af6ee92",
                  "fullPath" : "MomNumber"
                },
                "readonly" : "viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momNumber",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momDocumentTime_c5788ff4_43wr",
                "type" : "DateBox",
                "titleSourceType" : "static",
                "title" : "单据时间",
                "controlSource" : "Farris",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "c5788ff4-7a5b-4eb7-95c5-b1469d6201ca",
                  "fullPath" : "MomDocumentTime"
                },
                "readonly" : "viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "validation" : null,
                "value" : null,
                "editable" : true,
                "dateRange" : false,
                "showTime" : true,
                "showType" : 1,
                "dateFormat" : "yyyy-MM-dd HH:mm:ss",
                "returnFormat" : "yyyy-MM-dd HH:mm:ss",
                "maxValue" : null,
                "minValue" : null,
                "disableDates" : [ ],
                "showWeekNumbers" : false,
                "dateRangeDatesDelimiter" : "~",
                "shortcuts" : [ ],
                "fieldType" : "DateTime",
                "useDefault" : false,
                "holdPlace" : false,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "isTextArea" : true,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "localization" : false,
                "path" : "momDocumentTime",
                "localizationType" : "DateTime",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "autoHeight" : false,
                "maxHeight" : 500,
                "hourStep" : 1,
                "minuteStep" : 1,
                "secondStep" : 1,
                "firstDayOfWeek" : "mo",
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              }, {
                "id" : "momHandledBy_68bf130f_xnbl",
                "type" : "TextBox",
                "titleSourceType" : "static",
                "title" : "经手人",
                "appearance" : {
                  "class" : "col-12 col-md-12 col-xl-12 col-el-12"
                },
                "size" : null,
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy",
                  "field" : "68bf130f-ea3b-41e7-a0c3-864a15650973",
                  "fullPath" : "MomHandledBy"
                },
                "readonly" : "viewModel.stateMachine['editable']",
                "require" : false,
                "disable" : false,
                "placeHolder" : "",
                "format" : null,
                "validation" : null,
                "value" : null,
                "maxLength" : 36,
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "visible" : true,
                "holdPlace" : false,
                "isTextArea" : true,
                "isPassword" : false,
                "tabindex" : -1,
                "hasDefaultFocus" : false,
                "focusState" : null,
                "titleWidth" : null,
                "enableTips" : true,
                "path" : "momHandledBy",
                "enableAppend" : false,
                "inputAppendType" : "button",
                "inputAppendDisabled" : false,
                "formatValidation" : {
                  "type" : "none",
                  "expression" : "",
                  "message" : ""
                },
                "autoHeight" : false,
                "maxHeight" : 500,
                "labelAutoOverflow" : false,
                "updateOn" : "blur",
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true,
                "requireControlledByRules" : true
              } ],
              "controlsInline" : true,
              "formAutoIntl" : true,
              "visible" : true,
              "labelAutoOverflow" : false,
              "unifiedLayout" : {
                "uniqueColClassInSM" : 12,
                "uniqueColClassInMD" : 12,
                "uniqueColClassInLG" : 12,
                "uniqueColClassInEL" : 12
              }
            } ],
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            }
          } ],
          "visible" : true,
          "afterViewInit" : null
        }, {
          "id" : "dgmomglsymgjgzcrkmxb-component",
          "type" : "Component",
          "viewModel" : "dgmomglsymgjgzcrkmxb-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-is-subgrid"
          },
          "contents" : [ {
            "id" : "dgmomglsymgjgzcrkmxb-component-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-grid-is-sub f-utils-flex-column"
            },
            "size" : null,
            "contents" : [ {
              "id" : "dataGrid_dgmomglsymgjgzcrkmxb",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "dataSource" : "dgmomglsymgjgzcrkmxbs",
              "fields" : [ {
                "id" : "momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料编码/图号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialCode",
                  "field" : "d71bc940-f3f2-4b34-bc0f-97acc4bc7eb7",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialCode"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialCode",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_5lvx",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料编码/图号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomMaterialCode",
                    "field" : "d71bc940-f3f2-4b34-bc0f-97acc4bc7eb7",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialCode"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomMaterialCode",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料名称",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialName",
                  "field" : "34dc43b8-1db9-4ae4-a038-0ca2bc7894b8",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialName"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialName",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_rjf3",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料名称",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomMaterialName",
                    "field" : "34dc43b8-1db9-4ae4-a038-0ca2bc7894b8",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialName"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomMaterialName",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momDistributionStatus_b43bf692_bmt8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "发放状态",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDistributionStatus",
                  "field" : "b43bf692-6899-4d4e-b25b-ba02f0bcfefd",
                  "fullPath" : "MomDistributionStatus"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momDistributionStatus",
                "dataType" : "enum",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momDistributionStatus_b43bf692_aahc",
                  "type" : "EnumField",
                  "titleSourceType" : "static",
                  "title" : "发放状态",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDistributionStatus",
                    "field" : "b43bf692-6899-4d4e-b25b-ba02f0bcfefd",
                    "fullPath" : "MomDistributionStatus"
                  },
                  "placeHolder" : "",
                  "require" : false,
                  "disable" : false,
                  "enumData" : [ {
                    "name" : "未发放",
                    "value" : "0"
                  }, {
                    "name" : "部分发放",
                    "value" : "1"
                  }, {
                    "name" : "已发放",
                    "value" : "2"
                  } ],
                  "idField" : "value",
                  "textField" : "name",
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "multiSelect" : false,
                  "uri" : "",
                  "autoWidth" : true,
                  "enableClear" : false,
                  "onClear" : null,
                  "valueChanged" : null,
                  "onShown" : null,
                  "onHidden" : null,
                  "editable" : false,
                  "enableCancelSelected" : false,
                  "beforeShow" : null,
                  "beforeHide" : null,
                  "dataSourceType" : "static",
                  "viewType" : "text",
                  "noSearch" : false,
                  "maxSearchLength" : null,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momDistributionStatus",
                  "updateOn" : "blur",
                  "showDisabledItem" : true,
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : [ {
                  "name" : "未发放",
                  "value" : "0"
                }, {
                  "name" : "部分发放",
                  "value" : "1"
                }, {
                  "name" : "已发放",
                  "value" : "2"
                } ],
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "enum"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momApplicant_fb580753_39hk",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "申请人",
                "captionTemplate" : null,
                "dataField" : "momApplicant",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momApplicant",
                  "field" : "fb580753-4926-4ef5-9fde-8559c4f07d2c",
                  "fullPath" : "MomApplicant"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momApplicant_fb580753_x836",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "申请人",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momApplicant",
                    "field" : "fb580753-4926-4ef5-9fde-8559c4f07d2c"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momApplicant",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "物料类型",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomMaterialType",
                  "field" : "f4aabe0d-8a04-4315-836c-97291176f093",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomMaterialType",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_7tqy",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "物料类型",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomMaterialType",
                    "field" : "f4aabe0d-8a04-4315-836c-97291176f093",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomMaterialType"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomMaterialType",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momAssignmentGroup_061d134a_8wlc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "申领班组",
                "captionTemplate" : null,
                "dataField" : "momAssignmentGroup",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssignmentGroup",
                  "field" : "061d134a-f298-41aa-ae4e-7d0b988b358b",
                  "fullPath" : "MomAssignmentGroup"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momAssignmentGroup_061d134a_fymf",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "申领班组",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momAssignmentGroup",
                    "field" : "061d134a-f298-41aa-ae4e-7d0b988b358b"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momAssignmentGroup",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "型号",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomModelNumber",
                  "field" : "2162e35b-684b-409a-9ca7-b1fb26bc5155",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomModelNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomModelNumber",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomModelNumber_2162e35b_647x",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "型号",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomModelNumber",
                    "field" : "2162e35b-684b-409a-9ca7-b1fb26bc5155",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomModelNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomModelNumber",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "规格",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomSpecification",
                  "field" : "d6857d8e-e195-4e12-9642-4d0d907c47e1",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomSpecification"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomSpecification",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomSpecification_d6857d8e_s80t",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "规格",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomSpecification",
                    "field" : "d6857d8e-e195-4e12-9642-4d0d907c47e1",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomSpecification"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 100,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomSpecification",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomType_500fc48f_swop",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "分类",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomType",
                  "field" : "500fc48f-ca56-4134-9447-9838fe8ed23d",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomType"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomType",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomType_500fc48f_4cui",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "分类",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomType",
                    "field" : "500fc48f-ca56-4134-9447-9838fe8ed23d",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomType"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomType",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单位",
                "binding" : {
                  "type" : "Form",
                  "path" : "momToolinaId_MomToolinaId_MomUnit",
                  "field" : "17e96ad9-0f3a-47c0-ac5b-c9defd8df7d0",
                  "fullPath" : "MomToolinaId.MomToolinaId_MomUnit"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momToolinaId.momToolinaId_MomUnit",
                "dataType" : "string",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momToolinaId_MomToolinaId_MomUnit_17e96ad9_12sr",
                  "type" : "TextBox",
                  "titleSourceType" : "static",
                  "title" : "单位",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momToolinaId_MomToolinaId_MomUnit",
                    "field" : "17e96ad9-0f3a-47c0-ac5b-c9defd8df7d0",
                    "fullPath" : "MomToolinaId.MomToolinaId_MomUnit"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "format" : null,
                  "validation" : null,
                  "value" : null,
                  "maxLength" : 36,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "holdPlace" : false,
                  "isTextArea" : true,
                  "isPassword" : false,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "enableTips" : true,
                  "path" : "momToolinaId.momToolinaId_MomUnit",
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "formatValidation" : {
                    "type" : "none",
                    "expression" : "",
                    "message" : ""
                  },
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "none"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momNumber_c054a830_r6u0",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数量",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "c054a830-9267-4e9c-8dd3-9a5da9b6e57b",
                  "fullPath" : "MomNumber"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momNumber",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momNumber_c054a830_24gk",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "数量",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momNumber",
                    "field" : "c054a830-9267-4e9c-8dd3-9a5da9b6e57b",
                    "fullPath" : "MomNumber"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momNumber",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momDistributionNumber_aa6ac8c2_2yfa",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "发放数量",
                "captionTemplate" : null,
                "dataField" : "momDistributionNumber",
                "dataType" : "number",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDistributionNumber",
                  "field" : "aa6ac8c2-86e6-4c1a-b75f-defca3d138a9",
                  "fullPath" : "MomDistributionNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : {
                  "id" : "momDistributionNumber_aa6ac8c2_hbo2",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "发放数量",
                  "controlSource" : "Farris",
                  "appearance" : null,
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momDistributionNumber",
                    "field" : "aa6ac8c2-86e6-4c1a-b75f-defca3d138a9"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "showZero" : true,
                  "showButton" : true,
                  "path" : "momDistributionNumber",
                  "localization" : false,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "updateOn" : "blur",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "sortOrder" : null,
                "resizeable" : true,
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "styler" : "",
                "colTemplate" : "",
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : true,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              }, {
                "id" : "momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "实物库存",
                "binding" : {
                  "type" : "Form",
                  "path" : "momGJKCId_MomGJKCId_MomPhysicalInventory",
                  "field" : "15e929fd-f318-426f-9927-56f666f77a43",
                  "fullPath" : "MomGJKCId.MomGJKCId_MomPhysicalInventory"
                },
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "readonly" : true,
                "dataField" : "momGJKCId.momGJKCId_MomPhysicalInventory",
                "dataType" : "number",
                "displayTemplate" : null,
                "captionTemplate" : null,
                "editor" : {
                  "id" : "momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_7p0h",
                  "type" : "NumericBox",
                  "titleSourceType" : "static",
                  "title" : "实物库存",
                  "controlSource" : "Farris",
                  "appearance" : {
                    "class" : ""
                  },
                  "size" : null,
                  "binding" : {
                    "type" : "Form",
                    "path" : "momGJKCId_MomGJKCId_MomPhysicalInventory",
                    "field" : "15e929fd-f318-426f-9927-56f666f77a43",
                    "fullPath" : "MomGJKCId.MomGJKCId_MomPhysicalInventory"
                  },
                  "require" : false,
                  "disable" : false,
                  "placeHolder" : "",
                  "textAlign" : "left",
                  "precisionSourceType" : "static",
                  "precision" : 2,
                  "validation" : null,
                  "maxValue" : null,
                  "minValue" : null,
                  "step" : 1,
                  "useThousands" : true,
                  "formatter" : null,
                  "parser" : null,
                  "canNull" : true,
                  "bigNumber" : false,
                  "maxLength" : 18,
                  "holdPlace" : false,
                  "linkedLabelEnabled" : false,
                  "linkedLabelClick" : null,
                  "visible" : true,
                  "isTextArea" : true,
                  "tabindex" : -1,
                  "hasDefaultFocus" : false,
                  "focusState" : null,
                  "titleWidth" : null,
                  "localization" : false,
                  "showZero" : true,
                  "showButton" : true,
                  "enableAppend" : false,
                  "inputAppendType" : "button",
                  "inputAppendDisabled" : false,
                  "autoHeight" : false,
                  "maxHeight" : 500,
                  "path" : "momGJKCId.momGJKCId_MomPhysicalInventory",
                  "updateOn" : "blur",
                  "fieldValueChanging" : "",
                  "fieldValueChanged" : "",
                  "requireControlledByRules" : true
                },
                "draggable" : false,
                "frozen" : "none",
                "sortable" : true,
                "enumData" : null,
                "idField" : "value",
                "textField" : "name",
                "aggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "groupAggregate" : {
                  "type" : "none",
                  "formatter" : {
                    "type" : "none"
                  }
                },
                "linkedLabelEnabled" : false,
                "linkedLabelClick" : null,
                "textAlign" : "left",
                "hAlign" : "left",
                "vAlign" : "middle",
                "formatter" : {
                  "type" : "number",
                  "precision" : 2,
                  "thousand" : ",",
                  "decimal" : "."
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "visible" : true,
                "enableFilter" : false,
                "headerStyler" : "",
                "styler" : "",
                "localization" : false,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "bigNumber" : false,
                "visibleControlledByRules" : true,
                "readonlyControlledByRules" : true
              } ],
              "appearance" : {
                "class" : "f-component-grid f-utils-fill"
              },
              "size" : null,
              "disable" : false,
              "focusedItem" : null,
              "focusedIndex" : null,
              "pagination" : false,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageList" : false,
              "identifyField" : null,
              "multiSelect" : false,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "selectable" : null,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "editable" : "viewModel.stateMachine['editable']",
              "fieldEditable" : true,
              "fitColumns" : true,
              "autoFitColumns" : true,
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "onSelectionChange" : "",
              "styler" : "",
              "showLineNumber" : false,
              "appendRow" : "dgmomglsymgjgzcrkmxbAddItem1",
              "pageChange" : null,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "virtualized" : false,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "footerHeight" : 29,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "rowClick" : null,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 240,
              "rowHeight" : 30,
              "showPageSize" : false,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "maxHeight" : 300,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "pageSizeChanged" : null,
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "allways",
              "showScrollArrow" : false,
              "footerPosition" : "bottom",
              "footerStyler" : null,
              "selectOnEditing" : false,
              "selectionMode" : "default",
              "enableContextMenu" : false,
              "disableGroupOnEditing" : true,
              "enableSimpleMode" : false,
              "enableScheme" : false,
              "beforeEdit" : null,
              "nowrap" : true,
              "mergeCell" : false,
              "remoteSort" : false,
              "columnSorted" : null,
              "enableHeaderGroup" : false,
              "headerGroup" : null,
              "AutoColumnWidthUseDblclick" : true,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : null,
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollspyContainer" : false,
            "isLikeCardContainer" : false
          } ],
          "componentType" : "dataGrid",
          "visible" : true,
          "onInit" : null,
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "CardController.webcmd",
          "refedHandlers" : [ {
            "host" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
            "handler" : "Load"
          }, {
            "host" : "246a275c-88c9-4c8a-aa82-be6a950a4325",
            "handler" : "LoadAndAdd"
          }, {
            "host" : "70acc053-fa15-45be-851c-cf694e1bcaf7",
            "handler" : "LoadAndView"
          }, {
            "host" : "3e72ee6f-8f7b-4f29-aa0e-5887f2861117",
            "handler" : "LoadAndEdit"
          }, {
            "host" : "f90aadfa-988c-4da5-a5db-1416c3333794",
            "handler" : "Add"
          }, {
            "host" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
            "handler" : "Edit"
          }, {
            "host" : "31b814db-01e4-407d-8fad-0f08dbb01999",
            "handler" : "Save"
          }, {
            "host" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
            "handler" : "Cancel"
          }, {
            "host" : "c8504c24-33e8-487a-91ce-2218b803fe01",
            "handler" : "ChangeItem"
          }, {
            "host" : "4a0cfb1a-1262-41a2-aeb9-c8edd5c09683",
            "handler" : "ChangeItem"
          }, {
            "host" : "d9333153-fdd8-477c-adab-64f8724f60aa",
            "handler" : "AddItem"
          }, {
            "host" : "47e02981-49e9-4aa5-89ee-534bad5df5f3",
            "handler" : "RemoveItem"
          } ],
          "code" : "CardController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
          "path" : null,
          "name" : "ApproveController.webcmd",
          "refedHandlers" : [ {
            "host" : "0d34f338-b601-4716-8530-493b0752483b",
            "handler" : "submitWithBizDefKey"
          }, {
            "host" : "e492063e-a22d-4f23-8aed-7fe139843220",
            "handler" : "cancelSubmitWithDataId"
          } ],
          "code" : "ApproveController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebApprove"
        } ],
        "serviceRefs" : [ ],
        "projectName" : "bo-gjgz-front",
        "showType" : "page",
        "toolbar" : {
          "items" : { },
          "configs" : { }
        },
        "declarations" : {
          "events" : [ ],
          "commands" : [ ],
          "states" : [ ]
        },
        "subscriptions" : [ ],
        "extraImports" : [ ],
        "expressions" : [ ],
        "metadataId" : "c943f5cb-5ab9-4fef-8144-2f851f0987eb",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "button-add",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "f90aadfa-988c-4da5-a5db-1416c3333794",
                "label" : "Add1",
                "name" : "新增一条数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Create"
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-edit",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "a323e27b-b9c6-4848-93b9-f117403a94ff",
                "label" : "Edit1",
                "name" : "编辑当前数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Edit"
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-save",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "31b814db-01e4-407d-8fad-0f08dbb01999",
                "label" : "Save1",
                "name" : "保存变更",
                "handlerName" : "Save",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel"
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "4f5ed2ec-8def-4a3c-8e7b-397ea93010e8",
                "label" : "Cancel1",
                "name" : "取消变更",
                "handlerName" : "Cancel",
                "params" : [ {
                  "name" : "transitionAction",
                  "shownName" : "状态机动作",
                  "value" : "Cancel"
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-approve",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "0d34f338-b601-4716-8530-493b0752483b",
                "label" : "submitWithBizDefKey1",
                "name" : "提交审批",
                "handlerName" : "submitWithBizDefKey",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{basic-form-component}/id}"
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "84bc3cd1-76a6-4740-b20f-9a5b8ce880b9"
                }, {
                  "name" : "action",
                  "shownName" : "迁移动作（可选）",
                  "value" : ""
                } ],
                "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "label" : "ApproveController",
                "name" : "审批控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-cancel-approve",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "e492063e-a22d-4f23-8aed-7fe139843220",
                "label" : "cancelSubmitWithDataId1",
                "name" : "取消提交",
                "handlerName" : "cancelSubmitWithDataId",
                "params" : [ {
                  "name" : "dataId",
                  "shownName" : "表单数据id",
                  "value" : "{DATA~/#{basic-form-component}/id}"
                }, {
                  "name" : "bizDefKey",
                  "shownName" : "流程分类id",
                  "value" : "84bc3cd1-76a6-4740-b20f-9a5b8ce880b9"
                }, {
                  "name" : "action",
                  "shownName" : "迁移动作（可选）",
                  "value" : ""
                } ],
                "cmpId" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "a7cb7d01-9df1-4a32-8202-99c9d0f4c339",
                "label" : "ApproveController",
                "name" : "审批控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglsymgjgzcrkmxbAddButton",
            "viewModelId" : "dgmomglsymgjgzcrkmxb-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsymgjgzcrkmxb-component",
                "viewModelId" : "dgmomglsymgjgzcrkmxb-component-viewmodel"
              },
              "command" : {
                "id" : "d9333153-fdd8-477c-adab-64f8724f60aa",
                "label" : "dgmomglsymgjgzcrkmxbAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dgmomglsymgjgzcrkmxbRemoveButton",
            "viewModelId" : "dgmomglsymgjgzcrkmxb-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "click",
                "name" : "点击事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsymgjgzcrkmxb-component",
                "viewModelId" : "dgmomglsymgjgzcrkmxb-component-viewmodel"
              },
              "command" : {
                "id" : "47e02981-49e9-4aa5-89ee-534bad5df5f3",
                "label" : "dgmomglsymgjgzcrkmxbRemoveItem1",
                "name" : "删除一条子表数据",
                "handlerName" : "RemoveItem",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除子表数据的标识",
                  "value" : "{DATA~/#{dgmomglsymgjgzcrkmxb-component}/dgmomglsymgjgzcrkmxbs/id}"
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "root-component",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onInit",
                "name" : "初始化事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "e05264fb-796d-43fb-b83b-9e2f3866c328",
                "label" : "Load1",
                "name" : "执行加载页面后初始方法",
                "handlerName" : "Load",
                "params" : [ {
                  "name" : "action",
                  "shownName" : "初始方法",
                  "value" : "{UISTATE~/#{root-component}/action}"
                } ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid_dgmomglsymgjgzcrkmxb",
            "viewModelId" : "dgmomglsymgjgzcrkmxb-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "appendRow",
                "name" : "回车新增行事件"
              },
              "targetComponent" : {
                "id" : "dgmomglsymgjgzcrkmxb-component",
                "viewModelId" : "dgmomglsymgjgzcrkmxb-component-viewmodel"
              },
              "command" : {
                "id" : "d9333153-fdd8-477c-adab-64f8724f60aa",
                "label" : "dgmomglsymgjgzcrkmxbAddItem1",
                "name" : "增加一条子表数据",
                "handlerName" : "AddItem",
                "params" : [ ],
                "cmpId" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "8172a979-2c80-4637-ace7-b13074d3f393",
                "label" : "CardController",
                "name" : "卡片控制器"
              }
            } ]
          }
        } ]
      },
      "options" : {
        "enableTextArea" : true,
        "renderMode" : "compile",
        "enableDeleteSourceCode" : true,
        "changeSetPolicy" : "valid",
        "enableServerSideChangeDetection" : true,
        "combineFormMode" : "custom",
        "publishFormProcess" : true
      }
    }
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
  "ExtendProperty" : "",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}