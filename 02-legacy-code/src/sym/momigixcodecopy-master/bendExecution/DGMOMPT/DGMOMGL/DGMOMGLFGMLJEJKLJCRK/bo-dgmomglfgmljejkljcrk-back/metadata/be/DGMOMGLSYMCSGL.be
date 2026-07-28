{
  "Header" : {
    "Code" : "DGMOMGLSYMCSGL",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back",
    "CertId" : null,
    "Name" : "厂商管理",
    "FileName" : "DGMOMGLSYMCSGL.be",
    "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "8283e643-edc9-438c-b286-51bb917f46a0",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
      "CertId" : null,
      "NameSpace" : "Inspur.Gsp.Common.CommonUdt",
      "Code" : "UpdateInformation",
      "Name" : "更新信息",
      "Type" : "UnifiedDataType",
      "BizobjectID" : "CommonUdt"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
      "Code" : "GCJMSYMGCGL",
      "Name" : "工厂管理",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "2e2ccf34-0f08-1439-96bc-32e2296a3710"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "dbe0e98e-199f-430c-bfa8-c2cd7f97980d",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back",
      "Code" : "DGMOMGLSYMCSGL.be",
      "Name" : "DGMOMGLSYMCSGL.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "e4ca6269-6433-35bc-95bc-65eabfc962d4"
    }
  } ],
  "Content" : {
    "ID" : "8283e643-edc9-438c-b286-51bb917f46a0",
    "Code" : "DGMOMGLSYMCSGL",
    "Name" : "厂商管理",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "ab3662ab-6155-47f0-a096-d959f41066f8"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "9bfbee67-786b-4e22-a387-3a7c14ae10ad",
      "Code" : "DGMOMGLSYMCSGL",
      "Name" : "厂商管理",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back.DGMOMGLSYMCSGL.DGMOMGLSYMCSGL",
      "ContainElements" : [ {
        "ID" : "1449bae7-44b9-4e92-b54d-e328c34ebd28",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "646e893d-85af-4eac-8117-f76d24ab835c",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "ab3662ab-6155-47f0-a096-d959f41066f8",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "17ef0bdd-3a57-4277-a7d1-d491a09f502c",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "eb784c21-88cc-44b1-b150-f80c638de168",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "0695fd1c-6c62-4a5e-8578-089195511e36",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "6e4802a0-a386-4d2a-aee3-f49981b138c2",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "c8a669fe-1d71-4b13-9076-23deca0df5be",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "58feeecb-ef2c-4699-8b4b-e14c8741bd56",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "83a98a38-fead-447e-81fb-427be4f2d407",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "5b5d1128-7a06-459b-ad74-825ec10293e6",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "33a6d79c-e0a3-4d1b-a0cc-34529a521842",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "7fa328fd-fcf6-43d6-a354-e08665f0f43b",
          "Code" : "MomCreateEdit_LastChangedOn",
          "Name" : "最后修改时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        } ],
        "Code" : "MomCreateEdit",
        "Name" : "数据新增和更新的人和时间",
        "MDataType" : "String",
        "Length" : 36,
        "IsUdt" : true,
        "EnableRtrim" : true,
        "UdtID" : "21a5a440-523f-4558-a432-7d71b5e19dfe",
        "UdtName" : "更新信息",
        "MappingRelation" : [ {
          "83a98a38-fead-447e-81fb-427be4f2d407" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "c8a669fe-1d71-4b13-9076-23deca0df5be" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "0695fd1c-6c62-4a5e-8578-089195511e36" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "33a6d79c-e0a3-4d1b-a0cc-34529a521842" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "c76691cf-2061-4e6a-ab8a-1a02fa7ce84d",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "b5271105-555d-4651-93d6-6700c244ddcc",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "1b488738-83f3-4f4c-849c-8c6dff37b5c8",
        "LabelID" : "MomManufacturer",
        "ChildAssociations" : [ ],
        "ColumnID" : "17097870-d865-4e97-afe0-0cd936d1840f",
        "Code" : "MomManufacturer",
        "Name" : "厂商",
        "MDataType" : "String",
        "Length" : 200,
        "EnableRtrim" : true
      }, {
        "ID" : "22ff0fcb-8660-4d72-82e4-598eb86dbd7f",
        "LabelID" : "MomWorkShopID",
        "ChildAssociations" : [ {
          "ID" : "c3c49fed-f3a2-4ff3-bcc6-951eb0a4d749",
          "RefElementCollection" : [ {
            "ID" : "e18b9db2-815b-43c0-8029-6a3960932da2",
            "LabelID" : "MomWorkShopID_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "d8df55d8-5d2a-447e-92bb-c9a5a52cd738",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "EnableRtrim" : true
          }, {
            "ID" : "795cc197-68ad-422f-a71e-ef79e8387d17",
            "LabelID" : "MomWorkShopID_MomFactoryCode",
            "ChildAssociations" : [ ],
            "ColumnID" : "6ec9c4c6-2e8e-45d3-94fb-07754ca182d8",
            "Code" : "MomFactoryCode",
            "Name" : "工厂编码",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "8794af1c-33e6-4ae7-9466-3feaed5d47e9",
            "EnableRtrim" : true,
            "BillCodeConfig" : {
              "CanBillCode" : true,
              "CodeGenerateOccasion" : "SavingTime",
              "BillCodeName" : "工厂编码",
              "BillCodeID" : "e58944cc-c240-458b-8288-ee85ad2c0bf8"
            }
          }, {
            "ID" : "19c253be-c1f5-4a5a-9683-cb18a85bce92",
            "LabelID" : "MomWorkShopID_MomFactoryName",
            "ChildAssociations" : [ ],
            "ColumnID" : "0addebcb-fa9e-41c7-b902-0f6ca067fa88",
            "Code" : "MomFactoryName",
            "Name" : "工厂名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "535bc732-8cbd-499c-8e1c-1d2cb443c02b",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "1db7e42b-c6c4-4ea8-8c1d-120f11009e6e",
          "RefModelName" : "工厂管理",
          "RefModelCode" : "GCJMSYMGCGL",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back",
          "RefObjectID" : "add5bdfa-28a1-48a9-b1f5-71ca2b98d325",
          "RefObjectCode" : "GCJMSYMGCGL",
          "RefObjectName" : "工厂管理",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "55d5d440-a95e-4878-88e9-8f43e5f85280",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "22ff0fcb-8660-4d72-82e4-598eb86dbd7f",
            "TargetElementDisplay" : "车间ID"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "edabe148-c24c-4af4-8038-6115b683d967",
        "Code" : "MomWorkShopID",
        "Name" : "车间ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "106aeee9-1534-4224-816c-71001c3a713f",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c76691cf-2061-4e6a-ab8a-1a02fa7ce84d"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "1449bae7-44b9-4e92-b54d-e328c34ebd28",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "8283e643-edc9-438c-b286-51bb917f46a0"
    },
    "Variables" : {
      "ID" : "5ed28f53-8b23-4635-88ac-1fc986dd418b",
      "Code" : "DGMOMGLSYMCSGLVariable",
      "Name" : "厂商管理变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMLJEJKLJCRK.DGMOMGLFGMLJEJKLJCRK.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMLJEJKLJCRK/bo-dgmomglfgmljejkljcrk-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}