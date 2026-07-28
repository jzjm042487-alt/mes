{
  "Header" : {
    "Code" : "GjgzcrkList",
    "Type" : "Form",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
    "CertId" : null,
    "Name" : "工具工装出入库列表",
    "FileName" : "GjgzcrkList.frm",
    "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "76f1fa67-dad9-4c49-93b7-2436f9250ce9",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "88dabc35-3d92-4cf9-91b6-67e4ff1daa24",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
      "Code" : "GjgzcrkList.frm",
      "Name" : "GjgzcrkList.frm",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "92125331-279e-9490-a9e7-3fbe92c72eed"
    }
  } ],
  "Content" : {
    "code" : null,
    "name" : null,
    "Id" : "76f1fa67-dad9-4c49-93b7-2436f9250ce9",
    "CreationDate" : null,
    "Contents" : {
      "module" : {
        "id" : "GjgzcrkList",
        "code" : "GjgzcrkList",
        "name" : "工具工装出入库列表",
        "caption" : "工具工装出入库列表",
        "type" : "Module",
        "creator" : "sym",
        "creationDate" : "2025-02-12T02:28:46.522Z",
        "updateVersion" : "191104",
        "showTitle" : true,
        "bootstrap" : "list-template",
        "templateId" : "list-template",
        "schemas" : [ {
          "eapiId" : "f4edd669-8b15-4477-b632-be4212f908d6",
          "eapiCode" : "GjgzcrkList_frm",
          "eapiName" : "工具工装出入库列表_frm",
          "eapiNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "voPath" : "DGMOMPT/DGMOMGL/gjgz/bo-gjgz-front/metadata/components",
          "voNameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front",
          "name" : "工具工装出入库列表_frm",
          "id" : "6f11ed88-3c04-4250-95cb-18ccfd472c2a",
          "sourceType" : "vo",
          "variables" : [ ],
          "entities" : [ {
            "name" : "工具工装出入库表",
            "id" : "511c6ee9-58b8-4431-9f49-1e176f3d636c",
            "type" : {
              "$type" : "EntityType",
              "fields" : [ {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : true,
                "name" : "主键",
                "id" : "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "ID",
                "label" : "id",
                "code" : "ID",
                "originalId" : "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
                "bindingField" : "id",
                "bindingPath" : "id"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "版本",
                "id" : "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "Version",
                "label" : "version",
                "code" : "Version",
                "originalId" : "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
                "bindingField" : "version",
                "bindingPath" : "version"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "申请人",
                "id" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomApplicant",
                "label" : "momApplicant",
                "code" : "MomApplicant",
                "originalId" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                "bindingField" : "momApplicant",
                "bindingPath" : "momApplicant"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "所属作业组",
                "id" : "ad510733-a6af-4739-a7dd-05cc7adfc32e",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomAssignmentGroup",
                "label" : "momAssignmentGroup",
                "code" : "MomAssignmentGroup",
                "originalId" : "ad510733-a6af-4739-a7dd-05cc7adfc32e",
                "bindingField" : "momAssignmentGroup",
                "bindingPath" : "momAssignmentGroup"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "单据状态",
                "id" : "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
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
                "label" : "momDocumentStatus",
                "code" : "MomDocumentStatus",
                "originalId" : "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
                "bindingField" : "momDocumentStatus",
                "bindingPath" : "momDocumentStatus"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "DateBox",
                  "format" : "'yyyy-MM-dd'"
                },
                "require" : false,
                "name" : "单据时间",
                "id" : "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
                "type" : {
                  "$type" : "DateTimeType",
                  "displayName" : "日期时间",
                  "name" : "DateTime"
                },
                "path" : "MomDocumentTime",
                "label" : "momDocumentTime",
                "code" : "MomDocumentTime",
                "originalId" : "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
                "bindingField" : "momDocumentTime",
                "bindingPath" : "momDocumentTime"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "单据类型",
                "id" : "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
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
                "label" : "momDocumentType",
                "code" : "MomDocumentType",
                "originalId" : "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
                "bindingField" : "momDocumentType",
                "bindingPath" : "momDocumentType"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "经手人",
                "id" : "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomHandledBy",
                "label" : "momHandledBy",
                "code" : "MomHandledBy",
                "originalId" : "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
                "bindingField" : "momHandledBy",
                "bindingPath" : "momHandledBy"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "单据编号",
                "id" : "dbd33155-394d-4f58-b6ad-a306f0e5b429",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomNumber",
                "label" : "momNumber",
                "code" : "MomNumber",
                "originalId" : "dbd33155-394d-4f58-b6ad-a306f0e5b429",
                "bindingField" : "momNumber",
                "bindingPath" : "momNumber"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "工序名称",
                "id" : "006344d5-461b-46f9-8edd-79153a2bb517",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomProcessName",
                "label" : "momProcessName",
                "code" : "MomProcessName",
                "originalId" : "006344d5-461b-46f9-8edd-79153a2bb517",
                "bindingField" : "momProcessName",
                "bindingPath" : "momProcessName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "出入库仓库(仓库信息 的ID)",
                "id" : "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWareHouseID",
                "label" : "momWareHouseID",
                "code" : "MomWareHouseID",
                "originalId" : "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
                "bindingField" : "momWareHouseID",
                "bindingPath" : "momWareHouseID"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "数据所属车间",
                "id" : "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 500,
                  "name" : "String"
                },
                "path" : "MomWorkShopId",
                "label" : "momWorkShopId",
                "code" : "MomWorkShopId",
                "originalId" : "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
                "bindingField" : "momWorkShopId",
                "bindingPath" : "momWorkShopId"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "备注",
                "id" : "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomNotes",
                "label" : "momNotes",
                "code" : "MomNotes",
                "originalId" : "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
                "bindingField" : "momNotes",
                "bindingPath" : "momNotes"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "发放人",
                "id" : "cece8d38-70a7-4779-ac18-665a2b184ef7",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomIssuedBy",
                "label" : "momIssuedBy",
                "code" : "MomIssuedBy",
                "originalId" : "cece8d38-70a7-4779-ac18-665a2b184ef7",
                "bindingField" : "momIssuedBy",
                "bindingPath" : "momIssuedBy"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "出入库仓库名称",
                "id" : "99af2225-9323-4e51-9dd3-c324686b1a66",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomWareHouseName",
                "label" : "momWareHouseName",
                "code" : "MomWareHouseName",
                "originalId" : "99af2225-9323-4e51-9dd3-c324686b1a66",
                "bindingField" : "momWareHouseName",
                "bindingPath" : "momWareHouseName"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "CheckBox"
                },
                "require" : false,
                "name" : "数据状态(0:有效，1:无效)",
                "id" : "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
                "type" : {
                  "$type" : "BooleanType",
                  "displayName" : "布尔",
                  "name" : "Boolean"
                },
                "path" : "MomDataState",
                "label" : "momDataState",
                "code" : "MomDataState",
                "originalId" : "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
                "bindingField" : "momDataState",
                "bindingPath" : "momDataState"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "TextBox"
                },
                "require" : false,
                "name" : "审核人",
                "id" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                "type" : {
                  "$type" : "StringType",
                  "displayName" : "字符串",
                  "length" : 36,
                  "name" : "String"
                },
                "path" : "MomReviewer",
                "label" : "momReviewer",
                "code" : "MomReviewer",
                "originalId" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                "bindingField" : "momReviewer",
                "bindingPath" : "momReviewer"
              }, {
                "$type" : "ComplexField",
                "name" : "更新信息",
                "id" : "1b1b6357-0e11-45f3-a23f-ad9702cce721",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "AdministrativeInfo1b1b",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "创建人",
                    "id" : "1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.CreatedBy",
                    "label" : "createdBy",
                    "code" : "CreatedBy",
                    "originalId" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "bindingPath" : "momCreateEdit.createdBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "创建时间",
                    "id" : "1b1b6357-1961-459e-8e08-c613ea144d1c",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.CreatedOn",
                    "label" : "createdOn",
                    "code" : "CreatedOn",
                    "originalId" : "c4b07f76-1961-459e-8e08-c613ea144d1c",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "bindingPath" : "momCreateEdit.createdOn"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "最后修改人",
                    "id" : "1b1b6357-db7d-4441-a911-2d11ca7e8a44",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 256,
                      "name" : "String"
                    },
                    "path" : "MomCreateEdit.LastChangedBy",
                    "label" : "lastChangedBy",
                    "code" : "LastChangedBy",
                    "originalId" : "980fa808-db7d-4441-a911-2d11ca7e8a44",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "bindingPath" : "momCreateEdit.lastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "name" : "最后修改时间",
                    "id" : "1b1b6357-495b-4f29-a8fa-30644dd72fe6",
                    "type" : {
                      "$type" : "DateTimeType",
                      "displayName" : "日期时间",
                      "name" : "DateTime"
                    },
                    "path" : "MomCreateEdit.LastChangedOn",
                    "label" : "lastChangedOn",
                    "code" : "LastChangedOn",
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
                    "id" : "1b1b6357-a671-4a90-82ba-273972ffa1ab",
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
                    "id" : "1b1b6357-bc80-478d-a669-a4728588686c",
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
                "label" : "momCreateEdit",
                "code" : "MomCreateEdit",
                "originalId" : "1b1b6357-0e11-45f3-a23f-ad9702cce721",
                "bindingField" : "momCreateEdit",
                "bindingPath" : "momCreateEdit"
              }, {
                "$type" : "SimpleField",
                "defaultValue" : "",
                "readonly" : false,
                "multiLanguage" : false,
                "editor" : {
                  "$type" : "EnumField"
                },
                "require" : false,
                "name" : "类型（0：工具工装 1：劳保）",
                "id" : "095d2771-f5ed-4e2d-ba78-97b508e0506e",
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
                "label" : "momType",
                "code" : "MomType",
                "originalId" : "095d2771-f5ed-4e2d-ba78-97b508e0506e",
                "bindingField" : "momType",
                "bindingPath" : "momType"
              }, {
                "$type" : "ComplexField",
                "name" : "状态",
                "id" : "f519107a-0de8-4ee9-8ec5-b8bf2432f212",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "BillStateF519",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "name" : "状态",
                    "id" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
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
                    "label" : "billState",
                    "code" : "BillState",
                    "originalId" : "a0b19650-0101-468f-ae3f-40c76c0f06b0",
                    "bindingField" : "billStatus_BillState",
                    "bindingPath" : "billStatus.billState"
                  } ],
                  "displayName" : "状态"
                },
                "path" : "BillStatus",
                "label" : "billStatus",
                "code" : "BillStatus",
                "originalId" : "f519107a-0de8-4ee9-8ec5-b8bf2432f212",
                "bindingField" : "billStatus",
                "bindingPath" : "billStatus"
              }, {
                "$type" : "ComplexField",
                "name" : "流程实例",
                "id" : "3ae1f902-39d6-4585-9a19-c1c994a99277",
                "type" : {
                  "$type" : "ObjectType",
                  "name" : "ProcessInstance3ae1",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "defaultValue" : "",
                    "readonly" : false,
                    "multiLanguage" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "name" : "流程实例",
                    "id" : "3ae1f902-ad8f-4da3-a430-c8a7f2162135",
                    "type" : {
                      "$type" : "StringType",
                      "displayName" : "字符串",
                      "length" : 36,
                      "name" : "String"
                    },
                    "path" : "ProcessInstance.ProcessInstance",
                    "label" : "processInstance",
                    "code" : "ProcessInstance",
                    "originalId" : "2e1beb7d-ad8f-4da3-a430-c8a7f2162135",
                    "bindingField" : "processInstance_ProcessInstance",
                    "bindingPath" : "processInstance.processInstance"
                  } ],
                  "displayName" : "流程实例"
                },
                "path" : "ProcessInstance",
                "label" : "processInstance",
                "code" : "ProcessInstance",
                "originalId" : "3ae1f902-39d6-4585-9a19-c1c994a99277",
                "bindingField" : "processInstance",
                "bindingPath" : "processInstance"
              } ],
              "primary" : "id",
              "entities" : [ {
                "name" : "工具工装出入库明细表",
                "id" : "fdbeb08c-daf3-4ec2-ba7d-2cbef430857e",
                "type" : {
                  "$type" : "EntityType",
                  "fields" : [ {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : true,
                    "bindingPath" : "id",
                    "bindingField" : "id",
                    "name" : "ID",
                    "id" : "15018b55-a37b-4044-b31d-d4c4862511d5",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ID",
                    "label" : "id",
                    "originalId" : "15018b55-a37b-4044-b31d-d4c4862511d5",
                    "code" : "ID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "bindingPath" : "version",
                    "bindingField" : "version",
                    "name" : "版本",
                    "id" : "dd87ab4c-44b2-4a3e-bfe0-3f34273af0c5",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "Version",
                    "label" : "version",
                    "originalId" : "dd87ab4c-44b2-4a3e-bfe0-3f34273af0c5",
                    "code" : "Version"
                  }, {
                    "$type" : "ComplexField",
                    "bindingPath" : "momToolinaId",
                    "bindingField" : "momToolinaId",
                    "name" : "基础数据ID",
                    "id" : "ee49d23e-f287-4d82-b7ba-8f711974992d",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId",
                        "bindingField" : "momToolinaId",
                        "name" : "基础数据ID",
                        "id" : "9c3a08e8-1d47-4993-b5da-b5e345e35cbb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId",
                        "label" : "momToolinaId",
                        "originalId" : "9c3a08e8-1d47-4993-b5da-b5e345e35cbb",
                        "code" : "MomToolinaId"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_ID",
                        "bindingField" : "momToolinaId_MomToolinaId_ID",
                        "name" : "主键",
                        "id" : "8280e925-8109-4c95-bfda-a289d12e3235",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_ID",
                        "label" : "momToolinaId_ID",
                        "originalId" : "8280e925-8109-4c95-bfda-a289d12e3235",
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomMaterialCode",
                        "bindingField" : "momToolinaId_MomToolinaId_MomMaterialCode",
                        "name" : "物料编码/图号",
                        "id" : "0afccc94-9495-4432-9ab2-94381ada630b",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomMaterialCode",
                        "label" : "momToolinaId_MomMaterialCode",
                        "originalId" : "0afccc94-9495-4432-9ab2-94381ada630b",
                        "code" : "MomMaterialCode"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomMaterialName",
                        "bindingField" : "momToolinaId_MomToolinaId_MomMaterialName",
                        "name" : "物料名称",
                        "id" : "54e88f9c-dc67-4964-a224-1805970f91cb",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomMaterialName",
                        "label" : "momToolinaId_MomMaterialName",
                        "originalId" : "54e88f9c-dc67-4964-a224-1805970f91cb",
                        "code" : "MomMaterialName"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomMaterialType",
                        "bindingField" : "momToolinaId_MomToolinaId_MomMaterialType",
                        "name" : "物料类型",
                        "id" : "d6c1cdec-bf02-4888-8399-3d87c088d209",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomMaterialType",
                        "label" : "momToolinaId_MomMaterialType",
                        "originalId" : "d6c1cdec-bf02-4888-8399-3d87c088d209",
                        "code" : "MomMaterialType"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomModelNumber",
                        "bindingField" : "momToolinaId_MomToolinaId_MomModelNumber",
                        "name" : "型号",
                        "id" : "2c98ec39-65a0-4ce4-9e32-d198816d7c4d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomModelNumber",
                        "label" : "momToolinaId_MomModelNumber",
                        "originalId" : "2c98ec39-65a0-4ce4-9e32-d198816d7c4d",
                        "code" : "MomModelNumber"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomSpecification",
                        "bindingField" : "momToolinaId_MomToolinaId_MomSpecification",
                        "name" : "规格",
                        "id" : "e21caadb-f839-4218-a507-33ef378be12f",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 100,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomSpecification",
                        "label" : "momToolinaId_MomSpecification",
                        "originalId" : "e21caadb-f839-4218-a507-33ef378be12f",
                        "code" : "MomSpecification"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomType",
                        "bindingField" : "momToolinaId_MomToolinaId_MomType",
                        "name" : "分类",
                        "id" : "b8fe5b2a-7133-4428-bf72-db3509ac7f30",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomType",
                        "label" : "momToolinaId_MomType",
                        "originalId" : "b8fe5b2a-7133-4428-bf72-db3509ac7f30",
                        "code" : "MomType"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momToolinaId.momToolinaId_MomUnit",
                        "bindingField" : "momToolinaId_MomToolinaId_MomUnit",
                        "name" : "单位",
                        "id" : "3e8ab13c-5f78-432a-b253-ad04d20680ec",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomToolinaId.MomToolinaId_MomUnit",
                        "label" : "momToolinaId_MomUnit",
                        "originalId" : "3e8ab13c-5f78-432a-b253-ad04d20680ec",
                        "code" : "MomUnit"
                      } ],
                      "entities" : [ ],
                      "primary" : "momToolinaId",
                      "name" : "DGMOMGLSYMGJGZJCXXB9c3a",
                      "displayName" : "工具工装基础信息表"
                    },
                    "path" : "MomToolinaId",
                    "label" : "momToolinaId",
                    "originalId" : "ee49d23e-f287-4d82-b7ba-8f711974992d",
                    "code" : "MomToolinaId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "bindingPath" : "momNumber",
                    "bindingField" : "momNumber",
                    "name" : "数量",
                    "id" : "f2aa6d5f-cd03-4446-8700-4a7edea60dd8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomNumber",
                    "label" : "momNumber",
                    "originalId" : "f2aa6d5f-cd03-4446-8700-4a7edea60dd8",
                    "code" : "MomNumber"
                  }, {
                    "$type" : "ComplexField",
                    "bindingPath" : "momReservoirAreaId",
                    "bindingField" : "momReservoirAreaId",
                    "name" : "库区ID",
                    "id" : "e4d3eaff-7160-429f-a8b2-d1e150a7eb46",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId",
                        "bindingField" : "momReservoirAreaId",
                        "name" : "库区ID",
                        "id" : "3e481582-2160-4cba-b35c-44bdc1ecd453",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId",
                        "label" : "momReservoirAreaId",
                        "originalId" : "3e481582-2160-4cba-b35c-44bdc1ecd453",
                        "code" : "MomReservoirAreaId"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_ID",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_ID",
                        "name" : "主键",
                        "id" : "49d12c86-31c5-426c-85b3-3ca434ae6407",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_ID",
                        "label" : "momReservoirAreaId_ID",
                        "originalId" : "49d12c86-31c5-426c-85b3-3ca434ae6407",
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaCode",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaCode",
                        "name" : "库区编码",
                        "id" : "a7650ad7-f0f8-4c22-b9ec-51faf3448939",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 30,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
                        "label" : "momReservoirAreaId_MomReservoirAreaCode",
                        "originalId" : "a7650ad7-f0f8-4c22-b9ec-51faf3448939",
                        "code" : "MomReservoirAreaCode"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName",
                        "name" : "库区名称",
                        "id" : "f02edf89-9b05-4607-acae-a3d00108214d",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
                        "label" : "momReservoirAreaId_MomReservoirAreaName",
                        "originalId" : "f02edf89-9b05-4607-acae-a3d00108214d",
                        "code" : "MomReservoirAreaName"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "EnumField"
                        },
                        "require" : false,
                        "bindingPath" : "momReservoirAreaId.momReservoirAreaId_MomReservoirAreaType",
                        "bindingField" : "momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaType",
                        "name" : "库区类型",
                        "id" : "07c59736-08f8-47cc-9622-0909e7b5c698",
                        "type" : {
                          "$type" : "EnumType",
                          "enumValues" : [ {
                            "disabled" : false,
                            "name" : "普通存储",
                            "value" : "0"
                          }, {
                            "disabled" : false,
                            "name" : "烘焙存储",
                            "value" : "1"
                          }, {
                            "disabled" : false,
                            "name" : "在制品存储",
                            "value" : "2"
                          }, {
                            "disabled" : false,
                            "name" : "超期检修存储",
                            "value" : "3"
                          }, {
                            "disabled" : false,
                            "name" : "报废存储",
                            "value" : "4"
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
                        "path" : "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
                        "label" : "momReservoirAreaId_MomReservoirAreaType",
                        "originalId" : "07c59736-08f8-47cc-9622-0909e7b5c698",
                        "code" : "MomReservoirAreaType"
                      } ],
                      "entities" : [ ],
                      "primary" : "momReservoirAreaId",
                      "name" : "DGMOMGLLJJCKGLKQXX3e48",
                      "displayName" : "库区信息"
                    },
                    "path" : "MomReservoirAreaId",
                    "label" : "momReservoirAreaId",
                    "originalId" : "e4d3eaff-7160-429f-a8b2-d1e150a7eb46",
                    "code" : "MomReservoirAreaId"
                  }, {
                    "$type" : "ComplexField",
                    "bindingPath" : "momGoodSalLocationId",
                    "bindingField" : "momGoodSalLocationId",
                    "name" : "货位ID",
                    "id" : "b6ed2357-cdd6-4091-bc14-10ac976f7bfd",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId",
                        "bindingField" : "momGoodSalLocationId",
                        "name" : "货位ID",
                        "id" : "d05cfbcc-792f-4f93-83c3-cedbc3b8cc15",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodSalLocationId.MomGoodSalLocationId",
                        "label" : "momGoodSalLocationId",
                        "originalId" : "d05cfbcc-792f-4f93-83c3-cedbc3b8cc15",
                        "code" : "MomGoodSalLocationId"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_ID",
                        "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_ID",
                        "name" : "主键",
                        "id" : "81ebf117-8c0c-4f02-a3f9-a55e8f63db59",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodSalLocationId.MomGoodSalLocationId_ID",
                        "label" : "momGoodSalLocationId_ID",
                        "originalId" : "81ebf117-8c0c-4f02-a3f9-a55e8f63db59",
                        "code" : "ID"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation",
                        "bindingField" : "momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation",
                        "name" : "货位",
                        "id" : "3c1b73b8-d6c8-4880-897e-a7499a3909e9",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 99,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
                        "label" : "momGoodSalLocationId_MomGoodsAllocation",
                        "originalId" : "3c1b73b8-d6c8-4880-897e-a7499a3909e9",
                        "code" : "MomGoodsAllocation"
                      } ],
                      "entities" : [ ],
                      "primary" : "momGoodSalLocationId",
                      "name" : "DGMOMGLLJJCKGLHWXXD05c",
                      "displayName" : "货位信息"
                    },
                    "path" : "MomGoodSalLocationId",
                    "label" : "momGoodSalLocationId",
                    "originalId" : "b6ed2357-cdd6-4091-bc14-10ac976f7bfd",
                    "code" : "MomGoodSalLocationId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "bindingPath" : "momLendReturnNumber",
                    "bindingField" : "momLendReturnNumber",
                    "name" : "借出还回数",
                    "id" : "adb27f57-4300-4324-b07c-0daf2cb61ae8",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomLendReturnNumber",
                    "label" : "momLendReturnNumber",
                    "originalId" : "adb27f57-4300-4324-b07c-0daf2cb61ae8",
                    "code" : "MomLendReturnNumber"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "bindingPath" : "momReturnTime",
                    "bindingField" : "momReturnTime",
                    "name" : "预计还回时间",
                    "id" : "e4520455-3e1a-4207-b308-f2e1ae6ca769",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomReturnTime",
                    "label" : "momReturnTime",
                    "originalId" : "e4520455-3e1a-4207-b308-f2e1ae6ca769",
                    "code" : "MomReturnTime"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "bindingPath" : "momScrapQuantity",
                    "bindingField" : "momScrapQuantity",
                    "name" : "报废数量",
                    "id" : "21c32dd4-5d7f-4d25-bf81-2a885f40f091",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomScrapQuantity",
                    "label" : "momScrapQuantity",
                    "originalId" : "21c32dd4-5d7f-4d25-bf81-2a885f40f091",
                    "code" : "MomScrapQuantity"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momNotes",
                    "bindingField" : "momNotes",
                    "name" : "备注",
                    "id" : "546183a3-37c0-4de9-8b42-66f6bced5835",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomNotes",
                    "label" : "momNotes",
                    "originalId" : "546183a3-37c0-4de9-8b42-66f6bced5835",
                    "code" : "MomNotes"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "CheckBox"
                    },
                    "require" : false,
                    "bindingPath" : "momDataState",
                    "bindingField" : "momDataState",
                    "name" : "数据状态（0：有效 1：无效）",
                    "id" : "2c95e4bc-eef5-44e3-9cb6-e37b34d3b4de",
                    "type" : {
                      "$type" : "BooleanType",
                      "name" : "Boolean",
                      "displayName" : "布尔"
                    },
                    "path" : "MomDataState",
                    "label" : "momDataState",
                    "originalId" : "2c95e4bc-eef5-44e3-9cb6-e37b34d3b4de",
                    "code" : "MomDataState"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momCreateEdit_CreatedBy",
                    "bindingField" : "momCreateEdit_CreatedBy",
                    "name" : "创建人",
                    "id" : "2cf9404f-b8fa-468a-b902-fc978d4a0bed",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit_CreatedBy",
                    "label" : "momCreateEdit_CreatedBy",
                    "originalId" : "2cf9404f-b8fa-468a-b902-fc978d4a0bed",
                    "code" : "MomCreateEdit_CreatedBy"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "bindingPath" : "momCreateEdit_CreatedOn",
                    "bindingField" : "momCreateEdit_CreatedOn",
                    "name" : "创建时间",
                    "id" : "3f921a32-ceca-46d6-b559-5e6296cf8eb3",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit_CreatedOn",
                    "label" : "momCreateEdit_CreatedOn",
                    "originalId" : "3f921a32-ceca-46d6-b559-5e6296cf8eb3",
                    "code" : "MomCreateEdit_CreatedOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momCreateEdit_LastChangedBy",
                    "bindingField" : "momCreateEdit_LastChangedBy",
                    "name" : "最后修改人",
                    "id" : "7697552e-31e8-4098-bca9-03268a14f0cb",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 256,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomCreateEdit_LastChangedBy",
                    "label" : "momCreateEdit_LastChangedBy",
                    "originalId" : "7697552e-31e8-4098-bca9-03268a14f0cb",
                    "code" : "MomCreateEdit_LastChangedBy"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "bindingPath" : "momCreateEdit_LastChangedOn",
                    "bindingField" : "momCreateEdit_LastChangedOn",
                    "name" : "最后修改时间",
                    "id" : "fc9f42dd-2172-4fe5-b4ef-368915b78df8",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomCreateEdit_LastChangedOn",
                    "label" : "momCreateEdit_LastChangedOn",
                    "originalId" : "fc9f42dd-2172-4fe5-b4ef-368915b78df8",
                    "code" : "MomCreateEdit_LastChangedOn"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "DateBox",
                      "format" : "'yyyy-MM-dd'"
                    },
                    "require" : false,
                    "bindingPath" : "momScrapTime",
                    "bindingField" : "momScrapTime",
                    "name" : "报废时间",
                    "id" : "36ae35f9-bbab-4e9c-877b-4bf192e587fc",
                    "type" : {
                      "$type" : "DateTimeType",
                      "name" : "DateTime",
                      "displayName" : "日期时间"
                    },
                    "path" : "MomScrapTime",
                    "label" : "momScrapTime",
                    "originalId" : "36ae35f9-bbab-4e9c-877b-4bf192e587fc",
                    "code" : "MomScrapTime"
                  }, {
                    "$type" : "ComplexField",
                    "bindingPath" : "momGJKCId",
                    "bindingField" : "momGJKCId",
                    "name" : "工具库存表ID",
                    "id" : "c98ff161-7ea7-4d05-a5eb-95916ae2c2a0",
                    "type" : {
                      "$type" : "EntityType",
                      "fields" : [ {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momGJKCId.momGJKCId",
                        "bindingField" : "momGJKCId",
                        "name" : "工具库存表ID",
                        "id" : "9f32dd8a-b313-4180-b09f-7a0d8fa03ee7",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGJKCId.MomGJKCId",
                        "label" : "momGJKCId",
                        "originalId" : "9f32dd8a-b313-4180-b09f-7a0d8fa03ee7",
                        "code" : "MomGJKCId"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "NumericBox"
                        },
                        "require" : false,
                        "bindingPath" : "momGJKCId.momGJKCId_MomPhysicalInventory",
                        "bindingField" : "momGJKCId_MomGJKCId_MomPhysicalInventory",
                        "name" : "实物库存",
                        "id" : "5e789bd2-19ee-4254-b31a-049f8f57e4e7",
                        "type" : {
                          "$type" : "NumericType",
                          "length" : 18,
                          "name" : "Number",
                          "displayName" : "数字",
                          "precision" : 2
                        },
                        "path" : "MomGJKCId.MomGJKCId_MomPhysicalInventory",
                        "label" : "momGJKCId_MomPhysicalInventory",
                        "originalId" : "5e789bd2-19ee-4254-b31a-049f8f57e4e7",
                        "code" : "MomPhysicalInventory"
                      }, {
                        "$type" : "SimpleField",
                        "multiLanguage" : false,
                        "defaultValue" : "",
                        "readonly" : false,
                        "editor" : {
                          "$type" : "TextBox"
                        },
                        "require" : false,
                        "bindingPath" : "momGJKCId.momGJKCId_ID",
                        "bindingField" : "momGJKCId_MomGJKCId_ID",
                        "name" : "主键",
                        "id" : "8322535b-ca06-417c-b1c5-427332456724",
                        "type" : {
                          "$type" : "StringType",
                          "length" : 36,
                          "name" : "String",
                          "displayName" : "字符串"
                        },
                        "path" : "MomGJKCId.MomGJKCId_ID",
                        "label" : "momGJKCId_ID",
                        "originalId" : "8322535b-ca06-417c-b1c5-427332456724",
                        "code" : "ID"
                      } ],
                      "entities" : [ ],
                      "primary" : "momGJKCId",
                      "name" : "DGMOMGLSYMGJGZKCB9f32",
                      "displayName" : "工具工装库存表"
                    },
                    "path" : "MomGJKCId",
                    "label" : "momGJKCId",
                    "originalId" : "c98ff161-7ea7-4d05-a5eb-95916ae2c2a0",
                    "code" : "MomGJKCId"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "parentID",
                    "bindingField" : "parentID",
                    "name" : "工具工装出入库主表ID",
                    "id" : "a3c4a619-fcd7-4461-80e8-950178938b70",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "ParentID",
                    "label" : "parentID",
                    "originalId" : "a3c4a619-fcd7-4461-80e8-950178938b70",
                    "code" : "ParentID"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "bindingPath" : "momDistributionStatus",
                    "bindingField" : "momDistributionStatus",
                    "name" : "发放状态",
                    "id" : "d56abe30-30fa-45fd-ac1a-2dc487397761",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "未发放",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "部分发放",
                        "value" : "1"
                      }, {
                        "disabled" : false,
                        "name" : "已发放",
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
                    "path" : "MomDistributionStatus",
                    "label" : "momDistributionStatus",
                    "originalId" : "d56abe30-30fa-45fd-ac1a-2dc487397761",
                    "code" : "MomDistributionStatus"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "bindingPath" : "momDistributionNumber",
                    "bindingField" : "momDistributionNumber",
                    "name" : "发放数量",
                    "id" : "0a7d321e-8954-4712-b637-8201bd02f97c",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomDistributionNumber",
                    "label" : "momDistributionNumber",
                    "originalId" : "0a7d321e-8954-4712-b637-8201bd02f97c",
                    "code" : "MomDistributionNumber"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momApplicationReason",
                    "bindingField" : "momApplicationReason",
                    "name" : "申领原因",
                    "id" : "3cb4a969-8f43-4254-a1be-61f3006fd1c4",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 1000,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomApplicationReason",
                    "label" : "momApplicationReason",
                    "originalId" : "3cb4a969-8f43-4254-a1be-61f3006fd1c4",
                    "code" : "MomApplicationReason"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momAssignmentGroup",
                    "bindingField" : "momAssignmentGroup",
                    "name" : "申领班组（出库班组）",
                    "id" : "19f87b09-61d5-4c10-bdef-68bbd8902671",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomAssignmentGroup",
                    "label" : "momAssignmentGroup",
                    "originalId" : "19f87b09-61d5-4c10-bdef-68bbd8902671",
                    "code" : "MomAssignmentGroup"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "TextBox"
                    },
                    "require" : false,
                    "bindingPath" : "momApplicant",
                    "bindingField" : "momApplicant",
                    "name" : "申请人（出库人员）",
                    "id" : "351bd0ae-bc68-49e2-bb3f-8c84ec7b0ba3",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 100,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomApplicant",
                    "label" : "momApplicant",
                    "originalId" : "351bd0ae-bc68-49e2-bb3f-8c84ec7b0ba3",
                    "code" : "MomApplicant"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "EnumField"
                    },
                    "require" : false,
                    "bindingPath" : "momReplaceReturnState",
                    "bindingField" : "momReplaceReturnState",
                    "name" : "更换还回状态",
                    "id" : "91085a82-be1f-41ae-a7a5-3f4a5496b2e7",
                    "type" : {
                      "$type" : "EnumType",
                      "enumValues" : [ {
                        "disabled" : false,
                        "name" : "待归还",
                        "value" : "0"
                      }, {
                        "disabled" : false,
                        "name" : "部分归还",
                        "value" : "1"
                      }, {
                        "disabled" : false,
                        "name" : "已归还",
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
                    "path" : "MomReplaceReturnState",
                    "label" : "momReplaceReturnState",
                    "originalId" : "91085a82-be1f-41ae-a7a5-3f4a5496b2e7",
                    "code" : "MomReplaceReturnState"
                  }, {
                    "$type" : "SimpleField",
                    "multiLanguage" : false,
                    "defaultValue" : "",
                    "readonly" : false,
                    "editor" : {
                      "$type" : "NumericBox"
                    },
                    "require" : false,
                    "bindingPath" : "momReplaceNumber",
                    "bindingField" : "momReplaceNumber",
                    "name" : "已更换数量",
                    "id" : "3281580b-60ec-44a7-ae0f-413c85191b2f",
                    "type" : {
                      "$type" : "NumericType",
                      "length" : 18,
                      "name" : "Number",
                      "displayName" : "数字",
                      "precision" : 2
                    },
                    "path" : "MomReplaceNumber",
                    "label" : "momReplaceNumber",
                    "originalId" : "3281580b-60ec-44a7-ae0f-413c85191b2f",
                    "code" : "MomReplaceNumber"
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
                    "id" : "bdc1bb77-3ee1-47ca-a1b4-c8e3a15df6d0",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomGJKCMXId",
                    "label" : "momGJKCMXId",
                    "originalId" : "bdc1bb77-3ee1-47ca-a1b4-c8e3a15df6d0",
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
                    "id" : "2c7198b7-b033-4e92-bbfb-91c33f717b0f",
                    "type" : {
                      "$type" : "StringType",
                      "length" : 36,
                      "name" : "String",
                      "displayName" : "字符串"
                    },
                    "path" : "MomActualFFKcMxId",
                    "label" : "momActualFFKcMxId",
                    "originalId" : "2c7198b7-b033-4e92-bbfb-91c33f717b0f",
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
                    "id" : "d04caba1-4513-4618-af87-3e75575c542e",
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
                    "originalId" : "d04caba1-4513-4618-af87-3e75575c542e",
                    "code" : "MomBorrowingStatus"
                  } ],
                  "entities" : [ ],
                  "primary" : "id",
                  "name" : "DGMOMGLSYMGJGZCRKMXB",
                  "displayName" : "工具工装出入库明细表"
                },
                "label" : "dgmomglsymgjgzcrkmxbs",
                "code" : "DGMOMGLSYMGJGZCRKMXB"
              } ],
              "displayName" : "工具工装出入库表",
              "name" : "DGMOMGLSYMGJGZCRKB"
            },
            "label" : "dgmomglsymgjgzcrkbs",
            "code" : "DGMOMGLSYMGJGZCRKB"
          } ],
          "extendProperties" : {
            "enableStdTimeFormat" : true
          },
          "code" : "GjgzcrkList_frm",
          "sourceUri" : "api/dgmompt/dgmomgl/v1.0/GjgzcrkList_frm"
        } ],
        "states" : [ ],
        "contents" : [ ],
        "stateMachines" : [ {
          "id" : "GjgzcrkList_state_machine",
          "name" : "工具工装出入库列表_frm",
          "uri" : "1562382c-bf28-46ab-af19-b7aa3b98b3b7",
          "code" : "GjgzcrkList_frm",
          "nameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.gjgz.gjgz.Front"
        } ],
        "viewmodels" : [ {
          "id" : "root-viewmodel",
          "code" : "root-viewmodel",
          "name" : "工具工装出入库表",
          "fields" : [ ],
          "stateMachine" : "GjgzcrkList_state_machine",
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "code" : "Load1",
            "name" : "加载数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Load",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "code" : "Search1",
            "name" : "查询数据",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : ""
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            }, {
              "name" : "pageSize",
              "shownName" : "分页大小",
              "value" : ""
            }, {
              "name" : "pageIndex",
              "shownName" : "当前页码",
              "value" : ""
            } ],
            "handlerName" : "Search",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "code" : "RemoveRows1",
            "name" : "删除多行数据",
            "params" : [ {
              "name" : "ids",
              "shownName" : "待删除数据的标识",
              "value" : "{UISTATE~/#{data-grid-component}/ids}"
            } ],
            "handlerName" : "RemoveRows",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "77556491-41c0-4356-8ccf-25e39817060e",
            "code" : "Add1",
            "name" : "在新页签中新增数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndAdd1\"}"
            } ],
            "handlerName" : "Add",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "code" : "View1",
            "name" : "在新页签中查看数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToView",
              "shownName" : "待查看数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "View",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "code" : "Edit1",
            "name" : "在新页签中编辑数据",
            "params" : [ {
              "name" : "url",
              "shownName" : "功能菜单标识",
              "value" : ""
            }, {
              "name" : "params",
              "shownName" : "附加参数",
              "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
            }, {
              "name" : "idToEdit",
              "shownName" : "待编辑数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}",
              "defaultValue" : null
            } ],
            "handlerName" : "Edit",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "code" : "Remove1",
            "name" : "删除当前数据",
            "params" : [ {
              "name" : "id",
              "shownName" : "待删除数据的标识",
              "value" : "{DATA~/#{data-grid-component}/id}"
            } ],
            "handlerName" : "Remove",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "code" : "Filter1",
            "name" : "过滤并加载数据1",
            "params" : [ {
              "name" : "filter",
              "shownName" : "过滤条件",
              "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
            }, {
              "name" : "sort",
              "shownName" : "排序条件",
              "value" : ""
            } ],
            "handlerName" : "Filter",
            "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
            "shortcut" : { },
            "extensions" : [ ],
            "isInvalid" : false
          }, {
            "id" : "0d34f338-b601-4716-8530-493b0752483b",
            "code" : "submitWithBizDefKey1",
            "name" : "提交审批",
            "params" : [ {
              "name" : "dataId",
              "shownName" : "表单数据id",
              "value" : "{DATA~/#{data-grid-component}/id}"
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
              "value" : "{DATA~/#{data-grid-component}/id}"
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
          "states" : [ {
            "id" : "ad1250a9-fe0c-4dcf-81fe-9c2c52608c66",
            "category" : "locale",
            "code" : "originalFilterConditionList",
            "name" : "筛选方案筛选条件",
            "type" : "String"
          } ],
          "bindTo" : "/",
          "enableUnifiedSession" : false,
          "enableValidation" : false
        }, {
          "id" : "data-grid-component-viewmodel",
          "code" : "data-grid-component-viewmodel",
          "name" : "工具工装出入库表",
          "fields" : [ {
            "type" : "Form",
            "id" : "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
            "fieldName" : "id",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
            "fieldName" : "version",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
            "fieldName" : "momApplicant",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "ad510733-a6af-4739-a7dd-05cc7adfc32e",
            "fieldName" : "momAssignmentGroup",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
            "fieldName" : "momDocumentStatus",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
            "fieldName" : "momDocumentTime",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
            "fieldName" : "momDocumentType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
            "fieldName" : "momHandledBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "dbd33155-394d-4f58-b6ad-a306f0e5b429",
            "fieldName" : "momNumber",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "006344d5-461b-46f9-8edd-79153a2bb517",
            "fieldName" : "momProcessName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
            "fieldName" : "momWareHouseID",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
            "fieldName" : "momWorkShopId",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
            "fieldName" : "momNotes",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "cece8d38-70a7-4779-ac18-665a2b184ef7",
            "fieldName" : "momIssuedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "99af2225-9323-4e51-9dd3-c324686b1a66",
            "fieldName" : "momWareHouseName",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
            "fieldName" : "momDataState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
            "fieldName" : "momReviewer",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8",
            "fieldName" : "momCreateEdit_CreatedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1b1b6357-1961-459e-8e08-c613ea144d1c",
            "fieldName" : "momCreateEdit_CreatedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1b1b6357-db7d-4441-a911-2d11ca7e8a44",
            "fieldName" : "momCreateEdit_LastChangedBy",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "1b1b6357-495b-4f29-a8fa-30644dd72fe6",
            "fieldName" : "momCreateEdit_LastChangedOn",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          }, {
            "type" : "Form",
            "id" : "095d2771-f5ed-4e2d-ba78-97b508e0506e",
            "fieldName" : "momType",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
            "fieldName" : "billStatus_BillState",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "change"
          }, {
            "type" : "Form",
            "id" : "3ae1f902-ad8f-4da3-a430-c8a7f2162135",
            "fieldName" : "processInstance_ProcessInstance",
            "groupId" : null,
            "groupName" : null,
            "updateOn" : "blur"
          } ],
          "serviceRefs" : [ ],
          "commands" : [ {
            "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "code" : "ChangePage1",
            "name" : "切换页码",
            "params" : [ {
              "name" : "loadCommandName",
              "shownName" : "切换页面后回调方法",
              "value" : "Filter1"
            }, {
              "name" : "loadCommandFrameId",
              "shownName" : "目标组件",
              "value" : "#{root-component}"
            } ],
            "handlerName" : "ChangePage",
            "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
            "extensions" : [ ],
            "isInvalid" : false
          } ],
          "states" : [ ],
          "bindTo" : "/",
          "parent" : "root-viewmodel",
          "pagination" : {
            "enable" : true,
            "pageSize" : 20,
            "pageList" : "10,20,30,50,100"
          },
          "enableValidation" : false,
          "allowEmpty" : true
        } ],
        "components" : [ {
          "id" : "root-component",
          "type" : "Component",
          "componentType" : "Frame",
          "viewModel" : "root-viewmodel",
          "onInit" : "Filter1",
          "contents" : [ {
            "id" : "root-layout",
            "type" : "ContentContainer",
            "appearance" : {
              "class" : "f-page f-page-is-managelist f-page-has-scheme"
            },
            "size" : null,
            "contents" : [ {
              "id" : "query-scheme-section",
              "type" : "Section",
              "appearance" : {
                "class" : "f-section-scheme f-section-in-managelist"
              },
              "size" : null,
              "fill" : false,
              "expanded" : true,
              "showHeader" : false,
              "contents" : [ {
                "id" : "query-scheme-1",
                "type" : "QueryScheme",
                "appearance" : null,
                "fieldConfigs" : [ {
                  "id" : "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
                  "labelCode" : "ID",
                  "code" : "ID",
                  "name" : "主键",
                  "control" : {
                    "id" : "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
                  "labelCode" : "Version",
                  "code" : "Version",
                  "name" : "版本",
                  "control" : {
                    "id" : "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "Version",
                    "endFieldCode" : "Version"
                  }
                }, {
                  "id" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                  "labelCode" : "MomApplicant",
                  "code" : "MomApplicant",
                  "name" : "申请人",
                  "control" : {
                    "id" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "ad510733-a6af-4739-a7dd-05cc7adfc32e",
                  "labelCode" : "MomAssignmentGroup",
                  "code" : "MomAssignmentGroup",
                  "name" : "所属作业组",
                  "control" : {
                    "id" : "ad510733-a6af-4739-a7dd-05cc7adfc32e",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
                  "labelCode" : "MomDocumentStatus",
                  "code" : "MomDocumentStatus",
                  "name" : "单据状态",
                  "control" : {
                    "id" : "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
                  "labelCode" : "MomDocumentTime",
                  "code" : "MomDocumentTime",
                  "name" : "单据时间",
                  "control" : {
                    "id" : "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "MomDocumentTime",
                    "endFieldCode" : "MomDocumentTime"
                  }
                }, {
                  "id" : "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
                  "labelCode" : "MomDocumentType",
                  "code" : "MomDocumentType",
                  "name" : "单据类型",
                  "control" : {
                    "id" : "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
                  "labelCode" : "MomHandledBy",
                  "code" : "MomHandledBy",
                  "name" : "经手人",
                  "control" : {
                    "id" : "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "dbd33155-394d-4f58-b6ad-a306f0e5b429",
                  "labelCode" : "MomNumber",
                  "code" : "MomNumber",
                  "name" : "单据编号",
                  "control" : {
                    "id" : "dbd33155-394d-4f58-b6ad-a306f0e5b429",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "006344d5-461b-46f9-8edd-79153a2bb517",
                  "labelCode" : "MomProcessName",
                  "code" : "MomProcessName",
                  "name" : "工序名称",
                  "control" : {
                    "id" : "006344d5-461b-46f9-8edd-79153a2bb517",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
                  "labelCode" : "MomWareHouseID",
                  "code" : "MomWareHouseID",
                  "name" : "出入库仓库(仓库信息 的ID)",
                  "control" : {
                    "id" : "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
                  "labelCode" : "MomWorkShopId",
                  "code" : "MomWorkShopId",
                  "name" : "数据所属车间",
                  "control" : {
                    "id" : "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
                  "labelCode" : "MomNotes",
                  "code" : "MomNotes",
                  "name" : "备注",
                  "control" : {
                    "id" : "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "cece8d38-70a7-4779-ac18-665a2b184ef7",
                  "labelCode" : "MomIssuedBy",
                  "code" : "MomIssuedBy",
                  "name" : "发放人",
                  "control" : {
                    "id" : "cece8d38-70a7-4779-ac18-665a2b184ef7",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "99af2225-9323-4e51-9dd3-c324686b1a66",
                  "labelCode" : "MomWareHouseName",
                  "code" : "MomWareHouseName",
                  "name" : "出入库仓库名称",
                  "control" : {
                    "id" : "99af2225-9323-4e51-9dd3-c324686b1a66",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
                  "labelCode" : "MomDataState",
                  "code" : "MomDataState",
                  "name" : "数据状态(0:有效，1:无效)",
                  "control" : {
                    "id" : "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "2",
                    "enumValues" : [ {
                      "value" : true,
                      "name" : "true"
                    }, {
                      "value" : false,
                      "name" : "false"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                  "labelCode" : "MomReviewer",
                  "code" : "MomReviewer",
                  "name" : "审核人",
                  "control" : {
                    "id" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8",
                  "labelCode" : "MomCreateEdit.CreatedBy",
                  "code" : "CreatedBy",
                  "name" : "创建人",
                  "control" : {
                    "id" : "1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1b1b6357-1961-459e-8e08-c613ea144d1c",
                  "labelCode" : "MomCreateEdit.CreatedOn",
                  "code" : "CreatedOn",
                  "name" : "创建时间",
                  "control" : {
                    "id" : "1b1b6357-1961-459e-8e08-c613ea144d1c",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "CreatedOn",
                    "endFieldCode" : "CreatedOn"
                  }
                }, {
                  "id" : "1b1b6357-db7d-4441-a911-2d11ca7e8a44",
                  "labelCode" : "MomCreateEdit.LastChangedBy",
                  "code" : "LastChangedBy",
                  "name" : "最后修改人",
                  "control" : {
                    "id" : "1b1b6357-db7d-4441-a911-2d11ca7e8a44",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1b1b6357-495b-4f29-a8fa-30644dd72fe6",
                  "labelCode" : "MomCreateEdit.LastChangedOn",
                  "code" : "LastChangedOn",
                  "name" : "最后修改时间",
                  "control" : {
                    "id" : "1b1b6357-495b-4f29-a8fa-30644dd72fe6",
                    "controltype" : "date",
                    "require" : false,
                    "format" : "yyyy-MM-dd",
                    "weekSelect" : false,
                    "startFieldCode" : "LastChangedOn",
                    "endFieldCode" : "LastChangedOn"
                  }
                }, {
                  "id" : "095d2771-f5ed-4e2d-ba78-97b508e0506e",
                  "labelCode" : "MomType",
                  "code" : "MomType",
                  "name" : "类型（0：工具工装 1：劳保）",
                  "control" : {
                    "id" : "095d2771-f5ed-4e2d-ba78-97b508e0506e",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
                    "enumValues" : [ {
                      "name" : "工具工装",
                      "value" : "0"
                    }, {
                      "name" : "劳保",
                      "value" : "1"
                    } ],
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "状态",
                  "control" : {
                    "id" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "3ae1f902-ad8f-4da3-a430-c8a7f2162135",
                  "labelCode" : "ProcessInstance.ProcessInstance",
                  "code" : "ProcessInstance",
                  "name" : "流程实例",
                  "control" : {
                    "id" : "3ae1f902-ad8f-4da3-a430-c8a7f2162135",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "presetFieldConfigs" : [ {
                  "id" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
                  "labelCode" : "BillStatus.BillState",
                  "code" : "BillState",
                  "name" : "状态",
                  "control" : {
                    "id" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
                    "controltype" : "dropdown",
                    "require" : false,
                    "valueType" : "1",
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
                    "className" : "",
                    "multiSelect" : false,
                    "panelHeight" : null,
                    "idField" : "value",
                    "textField" : "name",
                    "uri" : ""
                  }
                }, {
                  "id" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                  "labelCode" : "MomReviewer",
                  "code" : "MomReviewer",
                  "name" : "审核人",
                  "control" : {
                    "id" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                }, {
                  "id" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                  "labelCode" : "MomApplicant",
                  "code" : "MomApplicant",
                  "name" : "申请人",
                  "control" : {
                    "id" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                    "controltype" : "text",
                    "require" : false,
                    "className" : ""
                  }
                } ],
                "formId" : "GjgzcrkList",
                "isDisabled" : false,
                "presetQuerySolutionName" : "默认筛选方案",
                "onQuery" : "Filter1",
                "isControlInline" : true,
                "visible" : true,
                "binding" : null,
                "enableInitQuery" : false,
                "showCompleteLabel" : false,
                "expanded" : true,
                "enableHistory" : false,
                "filterText" : "筛选",
                "openAdvancedMode" : false,
                "queryAfterValueChange" : false,
                "hideOrgselector" : false
              } ],
              "visible" : true,
              "mainTitle" : "主标题",
              "subTitle" : "",
              "headerClass" : "",
              "titleClass" : "",
              "extendedHeaderAreaClass" : "",
              "toolbarClass" : "",
              "extendedAreaClass" : "",
              "contentTemplateClass" : "",
              "enableMaximize" : false,
              "enableAccordion" : true,
              "accordionMode" : "default",
              "headerTemplate" : "",
              "titleTemplate" : "",
              "extendedHeaderAreaTemplate" : "",
              "toolbarTemplate" : "",
              "extendedAreaTemplate" : "",
              "isScrollSpyItem" : false,
              "toolbar" : {
                "type" : "SectionToolbar",
                "position" : "inHead",
                "contents" : [ ]
              }
            }, {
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
                    "html" : "<span class=\"f-title-icon f-text-orna-manage\"><i class=\"f-icon f-icon-page-title-administer\"></i></span><h4 class=\"f-title-text\">{{'title'|lang:lang:'工具工装出入库列表'}}</h4>"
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
                    "appearance" : {
                      "class" : "btn-primary"
                    },
                    "disable" : "!viewModel.stateMachine['canAdd']",
                    "text" : "新增",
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
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canEdit']",
                    "text" : "编辑",
                    "visible" : true,
                    "click" : "Edit1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-view",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canView']",
                    "text" : "查看",
                    "visible" : true,
                    "click" : "View1",
                    "items" : [ ],
                    "usageMode" : "button",
                    "modalConfig" : null,
                    "visibleControlledByRules" : true,
                    "disableControlledByRules" : true
                  }, {
                    "id" : "button-delete",
                    "type" : "ToolBarItem",
                    "appearance" : null,
                    "disable" : "!viewModel.stateMachine['canRemove']",
                    "text" : "删除",
                    "visible" : true,
                    "click" : "Remove1",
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
                  "visible" : true,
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
              "id" : "page-main",
              "type" : "ContentContainer",
              "appearance" : {
                "class" : "f-page-main"
              },
              "size" : null,
              "contents" : [ {
                "id" : "data-grid-component-ref",
                "type" : "ComponentRef",
                "component" : "data-grid-component",
                "visible" : true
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
          "id" : "data-grid-component",
          "type" : "Component",
          "componentType" : "dataGrid",
          "viewModel" : "data-grid-component-viewmodel",
          "appearance" : {
            "class" : "f-struct-wrapper f-utils-fill-flex-column"
          },
          "onInit" : "",
          "contents" : [ {
            "id" : "data-grid-section",
            "type" : "Section",
            "appearance" : {
              "class" : "f-section-grid f-section-in-managelist"
            },
            "size" : null,
            "mainTitle" : "",
            "subTitle" : "",
            "headerClass" : "",
            "titleClass" : "",
            "extendedHeaderAreaClass" : "",
            "toolbarClass" : "",
            "extendedAreaClass" : "",
            "contentTemplateClass" : "",
            "fill" : true,
            "expanded" : true,
            "enableMaximize" : true,
            "enableAccordion" : true,
            "accordionMode" : "default",
            "showHeader" : false,
            "headerTemplate" : "",
            "titleTemplate" : "",
            "extendedHeaderAreaTemplate" : "",
            "toolbarTemplate" : "",
            "extendedAreaTemplate" : "",
            "contents" : [ {
              "id" : "dataGrid",
              "type" : "DataGrid",
              "controlSource" : "Farris",
              "appearance" : {
                "class" : "f-component-grid"
              },
              "size" : null,
              "dataSource" : "dgmomglsymgjgzcrkbs",
              "fields" : [ {
                "id" : "id_4efb3d65_fipi",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "主键",
                "captionTemplate" : null,
                "dataField" : "id",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "id",
                  "field" : "4efb3d65-6178-48ba-9524-787bfb6c4bbf",
                  "fullPath" : "ID"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "version_9cf5ada2_ulnu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "版本",
                "captionTemplate" : null,
                "dataField" : "version",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "version",
                  "field" : "9cf5ada2-18ef-495a-8de8-947ed6309ca9",
                  "fullPath" : "Version"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momApplicant_1f2c4c93_h10y",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "申请人",
                "captionTemplate" : null,
                "dataField" : "momApplicant",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momApplicant",
                  "field" : "1f2c4c93-bdbf-42e0-8e3d-51ce877bd346",
                  "fullPath" : "MomApplicant"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momAssignmentGroup_ad510733_00cc",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "所属作业组",
                "captionTemplate" : null,
                "dataField" : "momAssignmentGroup",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momAssignmentGroup",
                  "field" : "ad510733-a6af-4739-a7dd-05cc7adfc32e",
                  "fullPath" : "MomAssignmentGroup"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDocumentStatus_e509b989_1s1d",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据状态",
                "captionTemplate" : null,
                "dataField" : "momDocumentStatus",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentStatus",
                  "field" : "e509b989-46c4-4f73-a81f-f4f6e48af7f0",
                  "fullPath" : "MomDocumentStatus"
                },
                "enumData" : [ {
                  "name" : "已完成",
                  "value" : "0"
                }, {
                  "name" : "待出库",
                  "value" : "1"
                }, {
                  "name" : "借出待还回",
                  "value" : "2"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDocumentTime_4a0ea59b_2ot1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据时间",
                "captionTemplate" : null,
                "dataField" : "momDocumentTime",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentTime",
                  "field" : "4a0ea59b-cc1a-4f14-bcc4-15c9ec51ad62",
                  "fullPath" : "MomDocumentTime"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDocumentType_c223ff15_arfd",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据类型",
                "captionTemplate" : null,
                "dataField" : "momDocumentType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDocumentType",
                  "field" : "c223ff15-36ba-49a6-96b7-08e0d0a6fe54",
                  "fullPath" : "MomDocumentType"
                },
                "enumData" : [ {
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
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momHandledBy_da8f8545_0n29",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "经手人",
                "captionTemplate" : null,
                "dataField" : "momHandledBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momHandledBy",
                  "field" : "da8f8545-e0ab-4fbd-bd27-34e858343d6d",
                  "fullPath" : "MomHandledBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNumber_dbd33155_ur1x",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "单据编号",
                "captionTemplate" : null,
                "dataField" : "momNumber",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNumber",
                  "field" : "dbd33155-394d-4f58-b6ad-a306f0e5b429",
                  "fullPath" : "MomNumber"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momProcessName_006344d5_ctgg",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "工序名称",
                "captionTemplate" : null,
                "dataField" : "momProcessName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momProcessName",
                  "field" : "006344d5-461b-46f9-8edd-79153a2bb517",
                  "fullPath" : "MomProcessName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWareHouseID_b5867b1a_isz8",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出入库仓库(仓库信息 的ID)",
                "captionTemplate" : null,
                "dataField" : "momWareHouseID",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouseID",
                  "field" : "b5867b1a-caa3-43dd-8dba-0fd0170b1a14",
                  "fullPath" : "MomWareHouseID"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWorkShopId_54830d37_g9vf",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数据所属车间",
                "captionTemplate" : null,
                "dataField" : "momWorkShopId",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWorkShopId",
                  "field" : "54830d37-08d1-4ce8-9709-1f7fdc1a97e0",
                  "fullPath" : "MomWorkShopId"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momNotes_f48c12fe_1co7",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "备注",
                "captionTemplate" : null,
                "dataField" : "momNotes",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momNotes",
                  "field" : "f48c12fe-8baa-41b1-bf07-b0bb6d4a0942",
                  "fullPath" : "MomNotes"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momIssuedBy_cece8d38_6aes",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "发放人",
                "captionTemplate" : null,
                "dataField" : "momIssuedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momIssuedBy",
                  "field" : "cece8d38-70a7-4779-ac18-665a2b184ef7",
                  "fullPath" : "MomIssuedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momWareHouseName_99af2225_dfy2",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "出入库仓库名称",
                "captionTemplate" : null,
                "dataField" : "momWareHouseName",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momWareHouseName",
                  "field" : "99af2225-9323-4e51-9dd3-c324686b1a66",
                  "fullPath" : "MomWareHouseName"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momDataState_5c90a7cb_ro7n",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "数据状态(0:有效，1:无效)",
                "captionTemplate" : null,
                "dataField" : "momDataState",
                "dataType" : "boolean",
                "binding" : {
                  "type" : "Form",
                  "path" : "momDataState",
                  "field" : "5c90a7cb-f304-4b31-80be-2752ab47ebc5",
                  "fullPath" : "MomDataState"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "boolean",
                  "trueText" : "是",
                  "falseText" : "否"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momReviewer_69fbbf5f_3ffs",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "审核人",
                "captionTemplate" : null,
                "dataField" : "momReviewer",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momReviewer",
                  "field" : "69fbbf5f-4d93-45fc-aaa0-47d340669fd8",
                  "fullPath" : "MomReviewer"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedBy_1b1b6357_49kb",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedBy",
                  "field" : "1b1b6357-cbd0-415b-b9b5-2dd85c02e3d8",
                  "fullPath" : "MomCreateEdit.CreatedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_CreatedOn_1b1b6357_qe2o",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "创建时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.createdOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_CreatedOn",
                  "field" : "1b1b6357-1961-459e-8e08-c613ea144d1c",
                  "fullPath" : "MomCreateEdit.CreatedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_LastChangedBy_1b1b6357_nwpe",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改人",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedBy",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedBy",
                  "field" : "1b1b6357-db7d-4441-a911-2d11ca7e8a44",
                  "fullPath" : "MomCreateEdit.LastChangedBy"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momCreateEdit_LastChangedOn_1b1b6357_o0y1",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "最后修改时间",
                "captionTemplate" : null,
                "dataField" : "momCreateEdit.lastChangedOn",
                "dataType" : "datetime",
                "binding" : {
                  "type" : "Form",
                  "path" : "momCreateEdit_LastChangedOn",
                  "field" : "1b1b6357-495b-4f29-a8fa-30644dd72fe6",
                  "fullPath" : "MomCreateEdit.LastChangedOn"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                  "type" : "date",
                  "dateFormat" : "yyyy-MM-dd HH:mm:ss"
                },
                "showTips" : false,
                "tipContent" : null,
                "multiLanguage" : false,
                "enableFilter" : false,
                "headerStyler" : "",
                "localization" : false,
                "idField" : "value",
                "textField" : "name",
                "localizationType" : "DateTime",
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "momType_095d2771_qprh",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "类型（0：工具工装 1：劳保）",
                "captionTemplate" : null,
                "dataField" : "momType",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "momType",
                  "field" : "095d2771-f5ed-4e2d-ba78-97b508e0506e",
                  "fullPath" : "MomType"
                },
                "enumData" : [ {
                  "name" : "工具工装",
                  "value" : "0"
                }, {
                  "name" : "劳保",
                  "value" : "1"
                } ],
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "billStatus_BillState_f519107a_zwwu",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "状态",
                "captionTemplate" : null,
                "dataField" : "billStatus.billState",
                "dataType" : "enum",
                "binding" : {
                  "type" : "Form",
                  "path" : "billStatus_BillState",
                  "field" : "f519107a-0101-468f-ae3f-40c76c0f06b0",
                  "fullPath" : "BillStatus.BillState"
                },
                "enumData" : [ {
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
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              }, {
                "id" : "processInstance_ProcessInstance_3ae1f902_75t3",
                "type" : "GridField",
                "controlSource" : "Farris",
                "caption" : "流程实例",
                "captionTemplate" : null,
                "dataField" : "processInstance.processInstance",
                "dataType" : "string",
                "binding" : {
                  "type" : "Form",
                  "path" : "processInstance_ProcessInstance",
                  "field" : "3ae1f902-ad8f-4da3-a430-c8a7f2162135",
                  "fullPath" : "ProcessInstance.ProcessInstance"
                },
                "enumData" : null,
                "appearance" : null,
                "size" : {
                  "width" : 120
                },
                "displayTemplate" : null,
                "editor" : null,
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
                "readonly" : false,
                "visible" : true,
                "allowGrouping" : true,
                "tipMode" : "auto",
                "captionTipContent" : "",
                "captionTipStyler" : "",
                "localizationType" : "Date",
                "enableBatchEdit" : false,
                "visibleControlledByRules" : true
              } ],
              "focusedItem" : null,
              "focusedIndex" : null,
              "identifyField" : null,
              "multiSelect" : false,
              "selectable" : null,
              "showCheckbox" : false,
              "showAllCheckbox" : false,
              "checkOnSelect" : false,
              "selectOnCheck" : false,
              "itemTemplate" : null,
              "toolBar" : null,
              "summary" : null,
              "groupable" : false,
              "group" : null,
              "showGroupColumn" : true,
              "groupFormatter" : null,
              "groupStyler" : null,
              "groupFooter" : false,
              "fitColumns" : false,
              "autoFitColumns" : false,
              "virtualized" : false,
              "virtualizedAsyncLoad" : false,
              "scrollYLoad" : "ChangePage1",
              "onSelectionChange" : "",
              "fieldEditable" : false,
              "appendRow" : null,
              "disable" : false,
              "pageChange" : "ChangePage1",
              "pageSizeChanged" : "ChangePage1",
              "styler" : "",
              "multiSort" : false,
              "showBorder" : false,
              "striped" : true,
              "showLineNumber" : false,
              "disableRow" : null,
              "beforeSelect" : null,
              "beforeUnSelect" : null,
              "beforeCheck" : null,
              "beforeUnCheck" : null,
              "dblClickRow" : null,
              "showFooter" : false,
              "footerTemplate" : "",
              "footerDataFrom" : "client",
              "footerDataCommand" : null,
              "enableFilterRow" : false,
              "remoteFilter" : false,
              "showFilterBar" : false,
              "useControlPanel" : false,
              "autoHeight" : false,
              "showSelectedList" : false,
              "selectedItemFormatter" : null,
              "lineNumberWidth" : 36,
              "enableMorePageSelect" : false,
              "pagination" : true,
              "lockPagination" : "viewModel.stateMachine&&viewModel.stateMachine['editable']",
              "showPageSize" : false,
              "editable" : null,
              "fixedColumns" : [ ],
              "enableCommandColumn" : false,
              "onEditClicked" : "",
              "onDeleteClicked" : "",
              "commandColumnWidth" : 120,
              "showCommandColumn" : true,
              "checkedChange" : null,
              "footerHeight" : 29,
              "filterType" : "none",
              "enableSmartFilter" : false,
              "lineNumberTitle" : "",
              "rowClick" : null,
              "headerWrap" : false,
              "emptyTemplate" : null,
              "emptyDataHeight" : 36,
              "maxHeight" : 300,
              "rowHeight" : 30,
              "enableHighlightCell" : false,
              "enableEditCellStyle" : false,
              "showRowGroupPanel" : false,
              "enableDragColumn" : false,
              "groupSummaryPosition" : "groupFooterRow",
              "clearSelectionsWhenDataIsEmpty" : true,
              "keepSelect" : true,
              "enableEditByCard" : "none",
              "visible" : true,
              "showGotoInput" : false,
              "scrollBarShowMode" : "auto",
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
              "pagerContentTemplate" : null,
              "expandGroupRows" : true,
              "useBlankWhenDataIsEmpty" : false,
              "checked" : null,
              "unChecked" : null,
              "checkAll" : null,
              "unCheckAll" : null,
              "filterChanged" : null,
              "allowEmpty" : true,
              "pageList" : "10,20,30,50,100",
              "pageSize" : 20,
              "enableEditStateFilterSorting" : false,
              "showConfirmWhenSchemeChanged" : false,
              "enableSetMultiHeaders" : false
            } ],
            "visible" : true,
            "isScrollSpyItem" : false,
            "toolbar" : {
              "type" : "SectionToolbar",
              "position" : "inHead",
              "contents" : [ ]
            }
          } ],
          "visible" : true,
          "afterViewInit" : null
        } ],
        "webcmds" : [ {
          "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
          "path" : "/projects/packages/Inspur.GS.Gsp.Web.WebCmp/webcmd",
          "name" : "ListController.webcmd",
          "refedHandlers" : [ {
            "host" : "93ee1cd2-cf0b-40b3-b99f-958a3d1fad1c",
            "handler" : "Load"
          }, {
            "host" : "71ae8a4c-6202-4875-9246-2e2d959da37f",
            "handler" : "Search"
          }, {
            "host" : "77556491-41c0-4356-8ccf-25e39817060e",
            "handler" : "Add"
          }, {
            "host" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
            "handler" : "View"
          }, {
            "host" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
            "handler" : "Edit"
          }, {
            "host" : "6d5a354f-871f-43e6-82bc-7837184380d3",
            "handler" : "RemoveRows"
          }, {
            "host" : "1a1b7c33-38f0-469f-a017-223086ee6259",
            "handler" : "ChangePage"
          }, {
            "host" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
            "handler" : "Remove"
          } ],
          "code" : "ListController",
          "nameSpace" : "Inspur.GS.Gsp.Web.WebCmp"
        }, {
          "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
          "path" : "igix/Web/WebCmp/bo-webcmp/metadata/webcmd/data-commands",
          "name" : "LoadCommands.webcmd",
          "refedHandlers" : [ {
            "host" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
            "handler" : "Filter"
          } ],
          "code" : "LoadCommands",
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
        "metadataId" : "76f1fa67-dad9-4c49-93b7-2436f9250ce9",
        "actions" : [ {
          "sourceComponent" : {
            "id" : "query-scheme-1",
            "viewModelId" : "root-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "onQuery",
                "name" : "查询事件"
              },
              "targetComponent" : {
                "id" : "root-component",
                "viewModelId" : "root-viewmodel"
              },
              "command" : {
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
                } ],
                "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "label" : "LoadCommands",
                "name" : "数据加载相关命令"
              }
            } ]
          }
        }, {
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
                "id" : "77556491-41c0-4356-8ccf-25e39817060e",
                "label" : "Add1",
                "name" : "在新页签中新增数据",
                "handlerName" : "Add",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndAdd1\"}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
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
                "id" : "7ade9996-0531-4401-b1bc-fb9ec8ee3f8e",
                "label" : "Edit1",
                "name" : "在新页签中编辑数据",
                "handlerName" : "Edit",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndEdit1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToEdit",
                  "shownName" : "待编辑数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}",
                  "defaultValue" : null
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-view",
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
                "id" : "52fdcac3-46c8-466e-aa5d-19920ece2076",
                "label" : "View1",
                "name" : "在新页签中查看数据",
                "handlerName" : "View",
                "params" : [ {
                  "name" : "url",
                  "shownName" : "功能菜单标识",
                  "value" : ""
                }, {
                  "name" : "params",
                  "shownName" : "附加参数",
                  "value" : "{\"action\":\"LoadAndView1\", \"id\":\"{DATA~/#{data-grid-component}/id}\"}"
                }, {
                  "name" : "idToView",
                  "shownName" : "待查看数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "button-delete",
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
                "id" : "debae2dd-3387-48cf-90ba-96e74ab5a8e5",
                "label" : "Remove1",
                "name" : "删除当前数据",
                "handlerName" : "Remove",
                "params" : [ {
                  "name" : "id",
                  "shownName" : "待删除数据的标识",
                  "value" : "{DATA~/#{data-grid-component}/id}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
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
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                  "value" : "{DATA~/#{data-grid-component}/id}"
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
                "id" : "0d36eb0a-fe86-4769-b232-b84c72dcc02f",
                "label" : "Filter1",
                "name" : "过滤并加载数据1",
                "handlerName" : "Filter",
                "params" : [ {
                  "name" : "filter",
                  "shownName" : "过滤条件",
                  "value" : "{UISTATE~/#{root-component}/originalFilterConditionList}"
                }, {
                  "name" : "sort",
                  "shownName" : "排序条件",
                  "value" : ""
                } ],
                "cmpId" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "54bddc89-5f7e-4b91-9c45-80dd6606cfe9",
                "label" : "LoadCommands",
                "name" : "数据加载相关命令"
              }
            } ]
          }
        }, {
          "sourceComponent" : {
            "id" : "dataGrid",
            "viewModelId" : "data-grid-component-viewmodel",
            "map" : [ {
              "event" : {
                "label" : "pageChange",
                "name" : "切换页码事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            }, {
              "event" : {
                "label" : "pageSizeChanged",
                "name" : "分页条数变化事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
              }
            }, {
              "event" : {
                "label" : "scrollYLoad",
                "name" : "滚动加载事件"
              },
              "targetComponent" : {
                "id" : "data-grid-component",
                "viewModelId" : "data-grid-component-viewmodel"
              },
              "command" : {
                "id" : "1a1b7c33-38f0-469f-a017-223086ee6259",
                "label" : "ChangePage1",
                "name" : "切换页码",
                "handlerName" : "ChangePage",
                "params" : [ {
                  "name" : "loadCommandName",
                  "shownName" : "切换页面后回调方法",
                  "value" : "Filter1"
                }, {
                  "name" : "loadCommandFrameId",
                  "shownName" : "目标组件",
                  "value" : "#{root-component}"
                } ],
                "cmpId" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "isNewGenerated" : false,
                "isInvalid" : false
              },
              "controller" : {
                "id" : "70b4abd4-9f2c-4b7c-90e9-6ac6f4b74c72",
                "label" : "ListController",
                "name" : "列表控制器"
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
        "enableServerSideChangeDetection" : false,
        "publishFormProcess" : true,
        "combineFormMode" : "custom"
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