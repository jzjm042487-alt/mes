{
  "Header" : {
    "Code" : "DGMOMGLSYMRCLLCB",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "CertId" : null,
    "Name" : "热处理炉次表",
    "FileName" : "DGMOMGLSYMRCLLCB.be",
    "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de",
    "Language" : null,
    "Extendable" : false,
    "NameLanguage" : null,
    "ID" : "6d6050a2-c00c-429e-94ba-890bfcc75633",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.Gsp.Sys.User",
      "Code" : "GspUser",
      "Name" : "用户",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "User"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "174eeccf-fa93-448b-8e0a-27cacbbf1890",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
      "Code" : "DGMOMGLSYMXTSJSBTZ",
      "Name" : "设备台账",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "6412523c-ca77-55aa-946e-4752a00e22bb"
    }
  }, {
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
      "ID" : "a6be4f9b-a3a0-4b9b-9925-85f879a6aa50",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
      "Code" : "DGMOMGLSYMRCLLCB.be",
      "Name" : "DGMOMGLSYMRCLLCB.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "b8480bfb-4ebb-acd3-87e3-547a1fcb44de"
    }
  } ],
  "Content" : {
    "ID" : "6d6050a2-c00c-429e-94ba-890bfcc75633",
    "Code" : "DGMOMGLSYMRCLLCB",
    "Name" : "热处理炉次表",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back",
    "JavaGeneratingAssembly" : "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "8612bcd1-db8e-4eec-835f-ff843f7aa705"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "313f3950-e019-4836-b3c3-e68f89bf5736",
      "Code" : "DGMOMGLSYMRCLLCB",
      "Name" : "热处理炉次表",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB",
      "ContainElements" : [ {
        "ID" : "2bc6fef4-05f8-45b6-9e4e-f8f4ecc2aa58",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "0cfe9d52-174e-485d-8c72-9769d661e4aa",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "8612bcd1-db8e-4eec-835f-ff843f7aa705",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "ae8180ac-1520-441a-9fd4-e98760478f23",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "f1bb9150-5689-43e0-9bac-15d536624807",
        "LabelID" : "MomHeatTreatmentMethod",
        "ChildAssociations" : [ ],
        "ColumnID" : "699c67b3-cdcd-4fc4-911d-a18cb358441b",
        "Code" : "MomHeatTreatmentMethod",
        "Name" : "热处理方式",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentMethod.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "正火"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentMethod.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "回火"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentMethod.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "退火"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentMethod.3",
          "Index" : 3,
          "IsDefaultEnum" : false,
          "StringIndex" : "3",
          "Value" : "3",
          "Name" : "淬火"
        } ]
      }, {
        "ID" : "bda28f20-777f-46d7-81b1-f3ff63b97b87",
        "LabelID" : "MomHeatTreatmentTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "3365045e-ccc0-4d0b-aa99-7e532ddf3dd9",
        "Code" : "MomHeatTreatmentTime",
        "Name" : "热处理时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "8793c264-9139-4367-adf9-718c26502e29",
        "LabelID" : "MomEmployeeId",
        "ChildAssociations" : [ {
          "ID" : "7c23d3f2-2964-40db-b53f-c839929609f5",
          "RefElementCollection" : [ {
            "ID" : "441d86d2-dba6-4c0a-8cd7-43af0f122025",
            "LabelID" : "MomEmployeeId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "e576a189-a678-468f-856f-f657b245b5e6",
            "LabelID" : "MomEmployeeId_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "8793c264-9139-4367-adf9-718c26502e29",
            "TargetElementDisplay" : "热处理执行人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "98b6cb18-88c4-4e61-9024-18525ab4109a",
        "Code" : "MomEmployeeId",
        "Name" : "热处理执行人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1c9aebcc-8c63-4c2b-8c54-8099f6704e27",
        "LabelID" : "MomEquipmentId",
        "ChildAssociations" : [ {
          "ID" : "aee7679a-2834-4361-90a1-586529baf200",
          "RefElementCollection" : [ {
            "ID" : "9da7eda5-1368-46f7-9651-c34db53e5039",
            "LabelID" : "MomEquipmentId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "c5ea358a-14e7-4398-983e-c3b43184932d",
            "Code" : "ID",
            "Name" : "主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "03fe8078-0a68-47c6-abf7-3216ad06c6cb",
            "EnableRtrim" : true
          }, {
            "ID" : "07f61e7a-be35-4c47-9c09-17115d5f51dc",
            "LabelID" : "MomEquipmentId_MomEquipmentNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "fb16e560-310e-455e-ae75-22ee274fabb6",
            "Code" : "MomEquipmentNumber",
            "Name" : "设备编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "7cc1011d-a06b-4ae8-8c3e-7fb97849516a",
            "EnableRtrim" : true
          }, {
            "ID" : "6645f287-8f9a-416c-b3d2-41456c51a9f6",
            "LabelID" : "MomEquipmentId_MomEquipmentName",
            "ChildAssociations" : [ ],
            "ColumnID" : "c608177c-53d2-435f-bf2e-ca88cfa176c2",
            "Code" : "MomEquipmentName",
            "Name" : "设备名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "253c5a99-9e50-4813-b87c-2be22097c23d",
            "EnableRtrim" : true
          }, {
            "ID" : "d64e09c4-9a1d-4fb1-8874-c0ff691d2b6d",
            "LabelID" : "MomEquipmentId_MomSpecificationModel",
            "ChildAssociations" : [ ],
            "ColumnID" : "fcc6e20e-2236-4adb-879a-baab8ee133d1",
            "Code" : "MomSpecificationModel",
            "Name" : "规格型号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "6f6e3258-a52f-48f1-8ec8-18fd8932e501",
            "EnableRtrim" : true
          }, {
            "ID" : "fab4c4a3-2687-4b34-baab-43fe4b611776",
            "LabelID" : "MomEquipmentId_MomTypeNumber",
            "ChildAssociations" : [ ],
            "ColumnID" : "1aebf829-c8e9-4edd-9296-610d86b701ba",
            "Code" : "MomTypeNumber",
            "Name" : "类型编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "a04c8539-dc06-48cd-88b1-271420b2a1d8",
            "EnableRtrim" : true
          }, {
            "ID" : "662f78fd-5e78-4127-a480-6d236dedbb57",
            "LabelID" : "MomEquipmentId_MomTypeName",
            "ChildAssociations" : [ ],
            "ColumnID" : "20823541-9ec9-4fc0-9de3-3aa6db3b5403",
            "Code" : "MomTypeName",
            "Name" : "类型名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "dcb7837a-46bd-4c99-a7a1-cc16fb68eec0",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "174eeccf-fa93-448b-8e0a-27cacbbf1890",
          "RefModelName" : "设备台账",
          "RefModelCode" : "DGMOMGLSYMXTSJSBTZ",
          "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back",
          "RefObjectID" : "1149a2c9-45b9-4ba0-8cc2-9ebf8550e120",
          "RefObjectCode" : "DGMOMGLSYMXTSJSBTZ",
          "RefObjectName" : "设备台账",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "03fe8078-0a68-47c6-abf7-3216ad06c6cb",
            "SourceElementDisplay" : "主键",
            "TargetElement" : "1c9aebcc-8c63-4c2b-8c54-8099f6704e27",
            "TargetElementDisplay" : "热处理设备Id"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "DGMOMGLSYMXTSJSBTZ",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLSYMXTSJSBGL.DGMOMGLSYMXTSJSBGL.Back.DGMOMGLSYMXTSJSBTZ"
          }
        } ],
        "ColumnID" : "93fc88c2-22cd-4197-a336-2407de5556db",
        "Code" : "MomEquipmentId",
        "Name" : "热处理设备Id",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "fe673b6c-4bb7-40fc-93e3-b095827338b1",
        "LabelID" : "MomFurnaceBatch",
        "ChildAssociations" : [ ],
        "ColumnID" : "427bb179-3329-4106-9dbe-c21d528cfcd7",
        "Code" : "MomFurnaceBatch",
        "Name" : "炉批次",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "BillCodeConfig" : {
          "CanBillCode" : true,
          "CodeGenerateOccasion" : "SavingTime",
          "BillCodeName" : "热处理炉次编号",
          "BillCodeID" : "6849ef5d-ac61-40c1-8ef3-00a262b6daf7"
        }
      }, {
        "ID" : "ddb9d961-549d-4c4c-99ea-bd3045da0537",
        "LabelID" : "MomHeatTreatmentStatus",
        "ChildAssociations" : [ ],
        "ColumnID" : "a7cd4437-8f27-4fcd-b017-19a762ad5781",
        "Code" : "MomHeatTreatmentStatus",
        "Name" : "热处理状态",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentStatus.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "热处理中"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentStatus.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "热处理已完成"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomHeatTreatmentStatus.2",
          "Index" : 2,
          "IsDefaultEnum" : false,
          "StringIndex" : "2",
          "Value" : "2",
          "Name" : "暂存"
        } ]
      }, {
        "ID" : "42cccb61-d784-49c1-bf32-565b4ef9110d",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "42247228-89c1-4af9-a98d-fb373ddab2cf",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "39cc36ba-529a-480a-9ada-e70822173eed",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "d81e2153-c092-446a-8e35-ba01edd4c24c",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "030d56b0-315f-4c2b-8d14-ff221ff9c3c7",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "12385242-f2cf-44fc-81d0-57fcc12320ef",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1fe97429-90bc-4e92-b067-91c3dde0cade",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "b8214e3a-cb4a-470f-bcbd-a871e4ee20d0",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "dd8c4c55-c531-4ae5-b88b-25c8d6da55b4",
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
          "42247228-89c1-4af9-a98d-fb373ddab2cf" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "d81e2153-c092-446a-8e35-ba01edd4c24c" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        }, {
          "12385242-f2cf-44fc-81d0-57fcc12320ef" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "b8214e3a-cb4a-470f-bcbd-a871e4ee20d0" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        } ]
      }, {
        "ID" : "ef5ce738-f540-4d2f-ae59-69d9c1b7eb3a",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "b5b48aa5-7eff-406d-ac67-8972c84687a7",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "edc750aa-2f58-4bb2-9627-b2c379417fe6",
        "LabelID" : "MomStandardCardId",
        "ChildAssociations" : [ ],
        "ColumnID" : "9218fb83-8823-46a4-a73e-aab35b386b2f",
        "Code" : "MomStandardCardId",
        "Name" : "热处理典卡表Id",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "ddc626fe-30fa-468f-885d-e828b11de95b",
        "LabelID" : "MomCompleteTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "375a929f-fd9e-4201-8ec3-9f642cb4ea4c",
        "Code" : "MomCompleteTime",
        "Name" : "热处理完成时间",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "02f83cac-b10a-4d66-a2ae-68774bf899a6",
        "LabelID" : "MomCompleteEmployeeId",
        "ChildAssociations" : [ {
          "ID" : "9abdad0c-2c3a-4081-91b8-7ebde0ba5c92",
          "RefElementCollection" : [ {
            "ID" : "60bf332b-d035-4706-a1c1-6b487d45ec9c",
            "LabelID" : "MomCompleteEmployeeId_ID",
            "ChildAssociations" : [ ],
            "ColumnID" : "634b6100-feab-41e0-be8f-6f30987ac7fd",
            "Code" : "ID",
            "Name" : "ID",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "EnableRtrim" : true
          }, {
            "ID" : "c8ff7fa8-3d52-4162-ac03-161582e789d3",
            "LabelID" : "MomCompleteEmployeeId_Name",
            "ChildAssociations" : [ ],
            "ColumnID" : "55569631-de1d-46a5-bf27-2d9663989d58",
            "Code" : "Name",
            "Name" : "名称",
            "MDataType" : "String",
            "Length" : 36,
            "IsMultiLanguage" : true,
            "IsRefElement" : true,
            "RefElementID" : "94fd1572-613c-4973-bf79-12e33c16a9ec",
            "EnableRtrim" : true
          }, {
            "ID" : "5ba3013e-28bf-405f-9add-61f40fc96677",
            "LabelID" : "MomCompleteEmployeeId_Code",
            "ChildAssociations" : [ ],
            "ColumnID" : "3c737876-3ae5-4018-960e-b9337a0afb94",
            "Code" : "Code",
            "Name" : "编号",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "9d25e0d7-0fb7-435f-a2de-438d371b97e4",
            "EnableRtrim" : true
          } ],
          "RefModelID" : "c31ae4d9-8ee1-43ec-a526-09720fb3f4c9",
          "RefModelName" : "用户",
          "RefModelCode" : "GspUser",
          "RefModelPkgName" : "Inspur.GS.Gsp.Sys.User",
          "RefObjectID" : "c8b9b61f-fc8b-4d5f-921b-4f56a3b00a08",
          "RefObjectCode" : "GspUser",
          "RefObjectName" : "用户",
          "KeyCollection" : [ {
            "RefDataModelName" : "",
            "SourceElement" : "82e52824-f8e1-46a1-841f-0f65582eafac",
            "SourceElementDisplay" : "ID",
            "TargetElement" : "02f83cac-b10a-4d66-a2ae-68774bf899a6",
            "TargetElementDisplay" : "热处理完成人"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GspUser",
            "ModelConfigId" : "GspUser"
          }
        } ],
        "ColumnID" : "b3c47649-e923-47b4-aba2-f27f1e05b07a",
        "Code" : "MomCompleteEmployeeId",
        "Name" : "热处理完成人",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "1720c836-e49a-42c8-b90a-1edfc49b742f",
        "LabelID" : "MomWorkShopId",
        "ChildAssociations" : [ {
          "ID" : "91ed5f6d-ff94-495f-a6ff-6aa50fc02ff6",
          "RefElementCollection" : [ {
            "ID" : "98a01e2b-8b14-4306-80ad-0b646f5f6b4b",
            "LabelID" : "MomWorkShopId_ID",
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
            "ID" : "a9958bed-8074-4030-9f91-dd3419e03923",
            "LabelID" : "MomWorkShopId_MomFactoryCode",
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
            "ID" : "693863b0-bd33-4fe5-9b22-891990a0ff27",
            "LabelID" : "MomWorkShopId_MomFactoryName",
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
          }, {
            "ID" : "0a8039bd-5f75-4dd2-99a8-50b42f0d5e4f",
            "LabelID" : "MomWorkShopId_MomFactoryShortName",
            "ChildAssociations" : [ ],
            "ColumnID" : "5f886ec4-4345-4f97-8a44-fb57019f90fc",
            "Code" : "MomFactoryShortName",
            "Name" : "工厂短名",
            "MDataType" : "String",
            "Length" : 36,
            "IsRefElement" : true,
            "RefElementID" : "4c27d6ed-a05c-4f67-a613-aba1fbaf205b",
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
            "TargetElement" : "1720c836-e49a-42c8-b90a-1edfc49b742f",
            "TargetElementDisplay" : "工厂ID"
          } ],
          "ForeignKeyConstraintType" : 0,
          "DeleteRuleType" : 1,
          "AssoModelInfo" : {
            "MainObjCode" : "GCJMSYMGCGL",
            "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYXTSJGCJM.DGMOMGLHQYXTSJGCJM.Back.GCJMSYMGCGL"
          }
        } ],
        "ColumnID" : "e2fb824e-0a1f-41b0-93e9-8eb814674bb1",
        "Code" : "MomWorkShopId",
        "Name" : "工厂ID",
        "ObjectType" : "Association",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "f4534992-14db-4d76-a593-25b03735591a",
        "LabelID" : "MomQCTaskID",
        "ChildAssociations" : [ ],
        "ColumnID" : "1812ff6a-2c92-40e2-bb89-04f870919045",
        "Code" : "MomQCTaskID",
        "Name" : "质检任务表单ID（自检）",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "597362ae-8d43-438a-acab-aa2b4c10632b",
        "LabelID" : "MomBWTemperature",
        "ChildAssociations" : [ ],
        "ColumnID" : "61dd1819-d178-45ef-bab1-c3d4f5136e4c",
        "Code" : "MomBWTemperature",
        "Name" : "保温温度",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "e3f2e5be-76ee-4808-80a9-f08b110253b8",
        "LabelID" : "MomBWTime",
        "ChildAssociations" : [ ],
        "ColumnID" : "8231f76b-5825-4e38-81bb-6ceaee69f4ae",
        "Code" : "MomBWTime",
        "Name" : "保温时间",
        "MDataType" : "Decimal",
        "Length" : 18,
        "Precision" : 2,
        "EnableRtrim" : true
      }, {
        "ID" : "a429d0a9-336b-48f2-9e3b-b18c0752d4e8",
        "LabelID" : "MomCoolMethod",
        "ChildAssociations" : [ ],
        "ColumnID" : "2c71e18e-31fb-41a1-9dfb-44ab37af35d5",
        "Code" : "MomCoolMethod",
        "Name" : "冷却方式",
        "ObjectType" : "Enum",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true,
        "EnumIndexType" : 1,
        "ContainEnumValues" : [ {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomCoolMethod.0",
          "Index" : 0,
          "IsDefaultEnum" : true,
          "StringIndex" : "0",
          "Value" : "0",
          "Name" : "空冷"
        }, {
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB.MomCoolMethod.1",
          "Index" : 1,
          "IsDefaultEnum" : false,
          "StringIndex" : "1",
          "Value" : "1",
          "Name" : "<300度空冷"
        } ]
      }, {
        "ID" : "bfccee79-d9fd-4f7a-bb25-81f2cf4c1c0d",
        "LabelID" : "MomQCTaskIDZJ",
        "ChildAssociations" : [ ],
        "ColumnID" : "4ac9850a-69b9-4acb-82ea-b7c37f715181",
        "Code" : "MomQCTaskIDZJ",
        "Name" : "质检任务表单ID（专检）",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "5b04d69e-9bfc-4a95-a31a-c9b8a64c1835",
        "Code" : "DGMOMGLSYMRCLLCMXB",
        "Name" : "热处理炉次明细表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCMXB",
        "ContainElements" : [ {
          "ID" : "1445e3f0-839c-46c0-832b-918a7f5c9c37",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "60641206-05a0-426e-be63-a75719d91a13",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "9d900401-9f54-4772-a78f-dfc0ec04dffc",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "cb6277d7-2f77-42be-9216-6e7ac49f06f1",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "d0b0bfbf-c213-4ccf-b6c5-4142436b4af1",
          "LabelID" : "MomLayerNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "e5d2100d-a16f-4e7e-972c-ec26763d870c",
          "Code" : "MomLayerNumber",
          "Name" : "热处理层号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "e200017e-777f-4054-aa14-6a3e73f3fc7f",
          "LabelID" : "MomXBKId",
          "ChildAssociations" : [ ],
          "ColumnID" : "701c50ce-9efe-45ed-9479-bcd1b73da866",
          "Code" : "MomXBKId",
          "Name" : "在制品Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "d937c534-61c1-4f1f-b67d-cfa215875959",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "77c7f6ec-3648-413e-ac3f-7ffdf05e531d",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "127ab29d-e71a-47af-a7e6-7ae115bb1e89",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "3944b862-0690-4d87-bd0c-6e360d4d7bf0",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "dd0fac99-7206-4028-b34f-b75306d2521e",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "c190a3d2-e0de-4629-b322-d4d377e60b9c",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "3b2f94c3-70b9-4e48-9b1f-892b321b0ce1",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "fd2efe11-1ed2-46dd-9bac-cf06b366f7f0",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "7c739cd1-add7-4ad0-a89c-ea8072c61b9b",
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
            "c190a3d2-e0de-4629-b322-d4d377e60b9c" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "77c7f6ec-3648-413e-ac3f-7ffdf05e531d" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "fd2efe11-1ed2-46dd-9bac-cf06b366f7f0" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "3944b862-0690-4d87-bd0c-6e360d4d7bf0" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          } ]
        }, {
          "ID" : "ff4df4c5-d469-4acc-b4ec-476ec6b05102",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "f3264cbd-f5b6-4d67-b2ce-6b5d2e0db83e",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "5abfd1c9-4173-437e-aa4f-45aea11449b2",
          "LabelID" : "MomHeatTreatmentNum",
          "ChildAssociations" : [ ],
          "ColumnID" : "fd2ebfa6-784b-40b4-8ae6-942a6a6acae5",
          "Code" : "MomHeatTreatmentNum",
          "Name" : "热处理数量",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "85211743-f38a-4e6a-bac8-fa5af8c711fd",
          "LabelID" : "MomDispatcherOrderId",
          "ChildAssociations" : [ ],
          "ColumnID" : "de5ea8b5-5739-48dc-ad04-84071199dfae",
          "Code" : "MomDispatcherOrderId",
          "Name" : "派工单Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "8523ddb2-23f8-4b2d-a6ef-9682259c3235",
          "LabelID" : "MomStyleNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "ac117c78-7ba5-4d5a-9e15-7bdc09f3ac24",
          "Code" : "MomStyleNumber",
          "Name" : "式样编号",
          "MDataType" : "String",
          "Length" : 255,
          "EnableRtrim" : true
        }, {
          "ID" : "3f1998e8-eb4d-4de5-bdc1-a54c1d61f954",
          "LabelID" : "MomDispatcherDetailId",
          "ChildAssociations" : [ ],
          "ColumnID" : "d18c602c-f34a-46c4-bb2a-9535fef73bcc",
          "Code" : "MomDispatcherDetailId",
          "Name" : "派工单详情id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "e0d719bb-0728-44bc-a1d7-53dd58243d69",
          "LabelID" : "MomSpotCheckScreen",
          "ChildAssociations" : [ ],
          "ColumnID" : "80277a5e-6488-4239-b6b0-2cebdcaca878",
          "Code" : "MomSpotCheckScreen",
          "Name" : "抽检管屏",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCMXB.MomSpotCheckScreen.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "最顶层管屏"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCMXB.MomSpotCheckScreen.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "中间层管屏"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCMXB.MomSpotCheckScreen.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "最底层管屏"
          } ]
        }, {
          "ID" : "d43784cd-eca8-410e-ae1e-a37a82d0671e",
          "LabelID" : "MomPosition",
          "ChildAssociations" : [ ],
          "ColumnID" : "fadfa7cb-ed1c-4759-a07f-a2a196c08fb9",
          "Code" : "MomPosition",
          "Name" : "位置",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "5cfa5267-bf3e-4bc7-8833-8e29318c5988",
          "LabelID" : "MomMaterial",
          "ChildAssociations" : [ ],
          "ColumnID" : "4205f444-2202-46a4-904b-114cdbc095f0",
          "Code" : "MomMaterial",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "9dd8fa0f-0cc0-4556-a64e-8ff4257caa49",
          "LabelID" : "MomSpecifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "edf1ebd7-dbfb-43ed-b010-a5f2003c93e4",
          "Code" : "MomSpecifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "326718c0-7c95-4a7c-9352-b1ec14bd04ff",
          "LabelID" : "jobNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "4c642431-9f66-4db1-b58a-2d29d3894b96",
          "Code" : "jobNumber",
          "Name" : "工号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "afa3b307-e338-4787-a431-7c4d668ba3c8",
          "LabelID" : "partNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "77c38e24-91f4-44ad-bd23-0ef1f3c8a358",
          "Code" : "partNumber",
          "Name" : "部件号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "d89ff3e5-a9ff-414c-8653-000f0ad0ecd8",
          "LabelID" : "compNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "a012669f-65df-48ac-b1d7-ff574385b636",
          "Code" : "compNumber",
          "Name" : "零件图号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "7402ebe0-23f9-4620-9834-c19c319190ed",
          "LabelID" : "batchNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "506acf15-fea9-420c-a03c-4b3bab838027",
          "Code" : "batchNo",
          "Name" : "批次号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "c020827b-b271-4d73-8944-cb98d6d1d5a8",
          "LabelID" : "materialForm",
          "ChildAssociations" : [ ],
          "ColumnID" : "3ce5435a-0305-457c-92f1-9f38378c4b41",
          "Code" : "materialForm",
          "Name" : "物料形式",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "51aeda42-f26b-403a-a6e0-d044b3230443",
          "LabelID" : "isQualified",
          "ChildAssociations" : [ ],
          "ColumnID" : "2b035fab-c366-470b-a621-cbd8c7eb6552",
          "Code" : "isQualified",
          "Name" : "是否合格",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCMXB.isQualified.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "不合格"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCMXB.isQualified.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "合格"
          } ]
        } ],
        "RefObjectName" : "9c169749-f65f-490c-b2a0-f87582d7a8ce",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "ff4df4c5-d469-4acc-b4ec-476ec6b05102"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "1445e3f0-839c-46c0-832b-918a7f5c9c37",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "6d6050a2-c00c-429e-94ba-890bfcc75633",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "9d900401-9f54-4772-a78f-dfc0ec04dffc",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "2bc6fef4-05f8-45b6-9e4e-f8f4ecc2aa58",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "313f3950-e019-4836-b3c3-e68f89bf5736"
      }, {
        "ID" : "dd819357-9686-440c-9452-189a3558fd99",
        "Code" : "DGMOMGLSYMRCLLCZCB",
        "Name" : "热处理炉次惊明细暂存表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCZCB",
        "ContainElements" : [ {
          "ID" : "6c322ba5-5787-4476-a1b1-b577badfb490",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "77bdcdc4-4902-4f9f-ba48-5d4a5ba074ad",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "9979e0bc-3b8a-416f-94dd-5ae34fdf42c1",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "015b4bbf-3160-4d45-9c63-5d5a5ee98670",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "fbeba9d4-2347-4a32-a961-140c276f5d89",
          "LabelID" : "MomLayerNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "6a264a7a-a2fa-458b-bbce-aa4195505d32",
          "Code" : "MomLayerNumber",
          "Name" : "热处理层号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "a3b1d594-0c7c-4b90-a02d-eb930a6de7b1",
          "LabelID" : "MomXBKId",
          "ChildAssociations" : [ ],
          "ColumnID" : "fbcce078-0d30-4fba-81b2-36ff1c0367fa",
          "Code" : "MomXBKId",
          "Name" : "在制品Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "115a67f4-4092-4df3-b4cf-4429a7bde9c4",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "2e7bf0d4-0201-47c3-b427-a095d022bd0f",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "fccb4b84-351c-48bb-b49d-3d725514ed27",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "5c98de49-49dd-4e83-a4a2-42fcd7ae4824",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "062c867a-c2a1-4078-822e-c63dd6e08bc1",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "5d3c0c60-0f58-4ae6-b71e-f131ffe185ef",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "668e1880-5d79-4b68-ab6d-d06251d05c40",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "6a3ac089-fbb1-4f8d-a1c1-0414d43a8d0c",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "d0e516a3-3692-4e29-8e82-3b64ef3cf64a",
            "Code" : "MomCreateEdit_LastChangedOn",
            "Name" : "最后修改时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "a2fbd14c-e821-44a4-8b85-3bc3748139ef",
            "LabelID" : "MomCreateEdit_CreatedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "c7e81a4a-6d8b-468d-858c-13c50aea8ac5",
            "Code" : "MomCreateEdit_CreatedById",
            "Name" : "创建人ID",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          }, {
            "ID" : "7476682e-41b1-4221-8fa4-88931b2ec86a",
            "LabelID" : "MomCreateEdit_LastChangedById",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "09582ca1-3f63-4c38-9702-259f0a73ff7f",
            "Code" : "MomCreateEdit_LastChangedById",
            "Name" : "最后修改人ID",
            "MDataType" : "String",
            "Length" : 36,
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
            "5d3c0c60-0f58-4ae6-b71e-f131ffe185ef" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "2e7bf0d4-0201-47c3-b427-a095d022bd0f" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          }, {
            "6a3ac089-fbb1-4f8d-a1c1-0414d43a8d0c" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "7476682e-41b1-4221-8fa4-88931b2ec86a" : "5001a33f-bc80-478d-a669-a4728588686c"
          }, {
            "a2fbd14c-e821-44a4-8b85-3bc3748139ef" : "cd3da972-a671-4a90-82ba-273972ffa1ab"
          }, {
            "5c98de49-49dd-4e83-a4a2-42fcd7ae4824" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          } ]
        }, {
          "ID" : "3ce1a804-ac9d-483d-8f19-329150950e5a",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "5cdb5887-80c5-45c5-8544-540e8e63711a",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "a342fc99-1fdb-476f-972c-2d8c0b626480",
          "LabelID" : "MomHeatTreatmentNum",
          "ChildAssociations" : [ ],
          "ColumnID" : "155de2ab-2ac6-40e1-95a0-7f5d3c386fa3",
          "Code" : "MomHeatTreatmentNum",
          "Name" : "热处理数量",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "c4ed50bc-54d6-4d47-89fa-d2f2a7c184a0",
          "LabelID" : "MomDispatcherOrderId",
          "ChildAssociations" : [ ],
          "ColumnID" : "1b018a8c-b8a8-4b3b-9ae8-d81d5008dcf3",
          "Code" : "MomDispatcherOrderId",
          "Name" : "派工单Id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "0a33d4c5-a5f9-4483-b472-98a3205d171b",
          "LabelID" : "MomStyleNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "6d2afc3f-bca0-4bf4-b2d9-83fcbd77bb17",
          "Code" : "MomStyleNumber",
          "Name" : "式样编号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "66bd278f-d07f-47fd-891f-3586322ff9b7",
          "LabelID" : "MomDispatcherDetailId",
          "ChildAssociations" : [ ],
          "ColumnID" : "e74cb581-9ae2-4adb-b558-f78f760ebd4e",
          "Code" : "MomDispatcherDetailId",
          "Name" : "派工单详情id",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "52ca2fd0-2671-4454-b66e-87e85e9e5010",
          "LabelID" : "MomSpotCheckScreen",
          "ChildAssociations" : [ ],
          "ColumnID" : "c6282443-7e3a-48ae-a0ca-be540e11e441",
          "Code" : "MomSpotCheckScreen",
          "Name" : "抽检管屏",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCZCB.MomSpotCheckScreen.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "最顶层管屏"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCZCB.MomSpotCheckScreen.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "中间层管屏"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCZCB.MomSpotCheckScreen.2",
            "Index" : 2,
            "IsDefaultEnum" : false,
            "StringIndex" : "2",
            "Value" : "2",
            "Name" : "最底层管屏"
          } ]
        }, {
          "ID" : "7b9abc5d-1412-4d55-9514-bff6eb2dbd8c",
          "LabelID" : "MomPosition",
          "ChildAssociations" : [ ],
          "ColumnID" : "58fb6067-02f3-4e5a-aee2-8821e4a4e316",
          "Code" : "MomPosition",
          "Name" : "位置",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "6e2e3b59-c084-4839-9297-3b557ca063fa",
          "LabelID" : "MomMaterial",
          "ChildAssociations" : [ ],
          "ColumnID" : "96a6f503-f1ab-4782-b6b5-a781255db9cf",
          "Code" : "MomMaterial",
          "Name" : "材质",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "23af24ee-9ac7-4eb5-ab76-a28a91b14860",
          "LabelID" : "MomSpecifications",
          "ChildAssociations" : [ ],
          "ColumnID" : "0fb0b746-6f34-4bff-910e-535816ec2c10",
          "Code" : "MomSpecifications",
          "Name" : "规格",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "768fa467-5af3-41ad-8aa3-81c1edb3af00",
          "LabelID" : "jobNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "766de9e2-a52b-4c3f-bd66-32a823df09a1",
          "Code" : "jobNumber",
          "Name" : "工号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "79dc1b1d-994d-4140-81a2-763a73d3f170",
          "LabelID" : "partNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "34816619-1641-4d69-9e68-8358e2f846c8",
          "Code" : "partNumber",
          "Name" : "部件号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "fd084225-e8e1-4d90-b7b6-ab4770f7fb11",
          "LabelID" : "compNumber",
          "ChildAssociations" : [ ],
          "ColumnID" : "eb8cf8a2-2a56-497d-945a-933eb83c0c6b",
          "Code" : "compNumber",
          "Name" : "零件图号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "ac12a4ed-d2f1-4f60-8afd-ae52bc6d7a38",
          "LabelID" : "batchNo",
          "ChildAssociations" : [ ],
          "ColumnID" : "519f7b14-3041-4739-bec9-3df651cdbf00",
          "Code" : "batchNo",
          "Name" : "批次号",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "7eceb64c-ce23-4f11-93f2-e1f945f57f17",
          "LabelID" : "materialForm",
          "ChildAssociations" : [ ],
          "ColumnID" : "f3637775-f820-4049-a961-bc6361883547",
          "Code" : "materialForm",
          "Name" : "物料形式",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        }, {
          "ID" : "79e2678f-18a5-4d7d-aeff-743173a3e007",
          "LabelID" : "isQualified",
          "ChildAssociations" : [ ],
          "ColumnID" : "7b5e33ee-2f19-4ac5-be2f-fb73b206cf30",
          "Code" : "isQualified",
          "Name" : "是否合格",
          "ObjectType" : "Enum",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true,
          "EnumIndexType" : 1,
          "ContainEnumValues" : [ {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCZCB.isQualified.0",
            "Index" : 0,
            "IsDefaultEnum" : true,
            "StringIndex" : "0",
            "Value" : "0",
            "Name" : "不合格"
          }, {
            "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back.DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCZCB.isQualified.1",
            "Index" : 1,
            "IsDefaultEnum" : false,
            "StringIndex" : "1",
            "Value" : "1",
            "Name" : "合格"
          } ]
        } ],
        "RefObjectName" : "c2dc10fd-53af-4a06-ac6e-9c2e1cc14251",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "3ce1a804-ac9d-483d-8f19-329150950e5a"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "6c322ba5-5787-4476-a1b1-b577badfb490",
          "GenerateType" : "Guid"
        },
        "BelongModelID" : "6d6050a2-c00c-429e-94ba-890bfcc75633",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "9979e0bc-3b8a-416f-94dd-5ae34fdf42c1",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "2bc6fef4-05f8-45b6-9e4e-f8f4ecc2aa58",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "313f3950-e019-4836-b3c3-e68f89bf5736"
      } ],
      "RefObjectName" : "c2b7d70b-6e53-4198-b9cb-f4c77f9fe6cc",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "ef5ce738-f540-4d2f-ae59-69d9c1b7eb3a"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "2bc6fef4-05f8-45b6-9e4e-f8f4ecc2aa58",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "6d6050a2-c00c-429e-94ba-890bfcc75633"
    },
    "Variables" : {
      "ID" : "6b2285c6-0f9f-433c-8b9d-d8f5d9c86a1d",
      "Code" : "DGMOMGLSYMRCLLCBVariable",
      "Name" : "热处理炉次表变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYWGZX.DGMOMGLHQYWGZX.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYWGZX/bo-dgmomglhqywgzx-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}