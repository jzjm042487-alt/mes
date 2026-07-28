{
  "Header" : {
    "Code" : "DGMOMGLHQYSYMCJGXWH",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "CertId" : null,
    "Name" : "车间工序维护",
    "FileName" : "DGMOMGLHQYSYMCJGXWH.be",
    "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39",
    "Language" : null,
    "Extendable" : false,
    "ID" : "a2942c63-db66-4a71-b6a2-e16b23493ac5",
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
      "ID" : "c2744734-4955-46ce-b6fe-f3906d72bbb5",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back",
      "Code" : "DgYjyStandardProcess",
      "Name" : "标准工序维护",
      "Type" : "GSPBusinessEntity",
      "BizobjectID" : "c45d050c-1a44-f599-b3bf-944d9849b734"
    }
  }, {
    "DependentMetadata" : {
      "ID" : "52e8fcae-0d2c-4df4-b617-e61c321451fd",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
      "Code" : "DGMOMGLHQYSYMCJGXWH.be",
      "Name" : "DGMOMGLHQYSYMCJGXWH.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "48ad40ac-bad5-bfdc-b9aa-a8bc0864dc39"
    }
  } ],
  "Content" : {
    "ID" : "a2942c63-db66-4a71-b6a2-e16b23493ac5",
    "Code" : "DGMOMGLHQYSYMCJGXWH",
    "Name" : "车间工序维护",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "9161c060-5fea-480f-9205-60577660c08f"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "986ba920-bbee-4abd-8e6b-189ef02bdb27",
      "Code" : "DGMOMGLHQYSYMCJGXWH",
      "Name" : "车间工序维护",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYSYMCJGXWH.DGMOMGLHQYSYMCJGXWH",
      "ContainElements" : [ {
        "ID" : "57940bc0-24de-49f7-9b96-e8df56c2bc3e",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "e98d00a7-aafb-4d00-961f-93ce1c11f4fe",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "9161c060-5fea-480f-9205-60577660c08f",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "c4540b3c-10af-4b0c-9bd2-911bbaf7cf39",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "ed5be334-beb4-443c-823c-ca9c8da87d37",
        "LabelID" : "ProcessCode",
        "ChildAssociations" : [ ],
        "ColumnID" : "a724476b-55d8-4f49-87fe-6aba3449db1b",
        "Code" : "ProcessCode",
        "Name" : "工序编码",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "88131abf-d500-4fc1-bb31-8d6a47471ab6",
        "LabelID" : "ProcessName",
        "ChildAssociations" : [ ],
        "ColumnID" : "423b6bb1-8db9-4e02-9700-801adcc16aea",
        "Code" : "ProcessName",
        "Name" : "工序名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "5dfa7041-a17f-40cc-b682-7476ef62f8ff",
        "LabelID" : "WorkHourMin",
        "ChildAssociations" : [ ],
        "ColumnID" : "b6dc15e4-f7d9-40a9-be6f-7262f3125f6e",
        "Code" : "WorkHourMin",
        "Name" : "工时公分",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "c4823809-8b46-4b57-af24-d4c4e45d1477",
        "LabelID" : "WorkHourMincoefficient",
        "ChildAssociations" : [ ],
        "ColumnID" : "38488fcf-04a2-42ba-ae7d-bedde880a7c6",
        "Code" : "WorkHourMincoefficient",
        "Name" : "工时公分系数",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "cbde98dd-e82a-4dab-9f41-3b50ea76f8a2",
        "LabelID" : "MomCreateEdit",
        "ChildAssociations" : [ ],
        "ChildElements" : [ {
          "ID" : "86dedbf6-c814-432c-980b-04d4344a3ce3",
          "LabelID" : "MomCreateEdit_CreatedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "fe7587f8-e3f7-44c0-adeb-955c2dd7f04a",
          "Code" : "MomCreateEdit_CreatedBy",
          "Name" : "创建人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "0382e938-2806-4a57-8ff6-8173af957ccf",
          "LabelID" : "MomCreateEdit_CreatedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "0db6e6f3-367f-4138-b64b-51ced3ed1d67",
          "Code" : "MomCreateEdit_CreatedOn",
          "Name" : "创建时间",
          "MDataType" : "DateTime",
          "EnableRtrim" : true
        }, {
          "ID" : "01d724c2-5909-481b-8a8a-de2d5ffb874b",
          "LabelID" : "MomCreateEdit_LastChangedBy",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "4074a122-69bf-4542-99a9-47af31ed13eb",
          "Code" : "MomCreateEdit_LastChangedBy",
          "Name" : "最后修改人",
          "MDataType" : "String",
          "Length" : 256,
          "EnableRtrim" : true
        }, {
          "ID" : "1c03699a-e445-480f-b174-c25d157fe4e8",
          "LabelID" : "MomCreateEdit_LastChangedOn",
          "I18nResourceInfoPrefix" : "",
          "ChildAssociations" : [ ],
          "ColumnID" : "1436ff08-b53b-4d78-9b70-65a73c43dc16",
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
          "01d724c2-5909-481b-8a8a-de2d5ffb874b" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
        }, {
          "1c03699a-e445-480f-b174-c25d157fe4e8" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
        }, {
          "86dedbf6-c814-432c-980b-04d4344a3ce3" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
        }, {
          "0382e938-2806-4a57-8ff6-8173af957ccf" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
        } ]
      }, {
        "ID" : "c9fb57b5-1c9b-4d21-880c-6ae524d06087",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "9d691d27-1ada-4ab0-8cfd-bf57c43bfa70",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)----",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      } ],
      "ContainChildObjects" : [ {
        "ID" : "8fd9555d-45a7-4660-8bed-a56ef84081ea",
        "Code" : "DGMOMGLCJGXWHS",
        "Name" : "车间维护子表",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYSYMCJGXWH.DGMOMGLCJGXWHS",
        "ContainElements" : [ {
          "ID" : "13d4d642-3daa-4e5c-8866-546ac1424c8e",
          "LabelID" : "ID",
          "ChildAssociations" : [ ],
          "ColumnID" : "8ce2a7f7-34f8-4dc5-9457-d3d6758a9e71",
          "Code" : "ID",
          "Name" : "主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "e395927c-80c7-488b-88cb-a41fa233d8cb",
          "LabelID" : "ParentID",
          "ChildAssociations" : [ ],
          "ColumnID" : "49a68e5a-7cac-4136-8c2d-9ff2c13de78e",
          "Code" : "ParentID",
          "Name" : "上级对象主键",
          "MDataType" : "String",
          "Length" : 36,
          "IsRequire" : true,
          "EnableRtrim" : true
        }, {
          "ID" : "73c98cf8-920c-4a70-9258-c13fd84d8aa6",
          "LabelID" : "MomCreateEdit",
          "ChildAssociations" : [ ],
          "ChildElements" : [ {
            "ID" : "bced5633-1bf6-45e1-b524-59a3db2a6d73",
            "LabelID" : "MomCreateEdit_CreatedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "fba4103f-d681-411a-8615-64544bffe1c1",
            "Code" : "MomCreateEdit_CreatedBy",
            "Name" : "创建人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "8ef57e5a-6d4a-4b89-890b-cc41ff1f33f8",
            "LabelID" : "MomCreateEdit_CreatedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "48614593-86fb-4669-9c33-542da4e00368",
            "Code" : "MomCreateEdit_CreatedOn",
            "Name" : "创建时间",
            "MDataType" : "DateTime",
            "EnableRtrim" : true
          }, {
            "ID" : "d7ada479-fef5-4991-b61a-8317abf25d90",
            "LabelID" : "MomCreateEdit_LastChangedBy",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "d546ab2f-09d9-4e46-bf5b-5a50ded98c7e",
            "Code" : "MomCreateEdit_LastChangedBy",
            "Name" : "最后修改人",
            "MDataType" : "String",
            "Length" : 256,
            "EnableRtrim" : true
          }, {
            "ID" : "f039e776-59e4-42c2-885f-9b5e469a2bff",
            "LabelID" : "MomCreateEdit_LastChangedOn",
            "I18nResourceInfoPrefix" : "",
            "ChildAssociations" : [ ],
            "ColumnID" : "eaed896b-272a-4d72-bcd9-a1793e5c36d2",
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
            "d7ada479-fef5-4991-b61a-8317abf25d90" : "980fa808-db7d-4441-a911-2d11ca7e8a44"
          }, {
            "8ef57e5a-6d4a-4b89-890b-cc41ff1f33f8" : "c4b07f76-1961-459e-8e08-c613ea144d1c"
          }, {
            "f039e776-59e4-42c2-885f-9b5e469a2bff" : "fde64ec2-495b-4f29-a8fa-30644dd72fe6"
          }, {
            "bced5633-1bf6-45e1-b524-59a3db2a6d73" : "06b8f722-cbd0-415b-b9b5-2dd85c02e3d8"
          } ]
        }, {
          "ID" : "0126a2de-7597-4ab1-a968-d2e81295eb6b",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "c21d2e39-1e8c-4743-8ce1-44c69939217f",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)----",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        }, {
          "ID" : "593ef960-bd5a-489e-af6a-7850ccf3dd62",
          "LabelID" : "StandArdWH",
          "ChildAssociations" : [ {
            "ID" : "78a5cdf4-8f9d-44e0-96bf-80aba5694304",
            "RefElementCollection" : [ {
              "ID" : "7604aefe-b381-44e3-9021-5470e66b1d03",
              "LabelID" : "StandArdWH_ID",
              "ChildAssociations" : [ ],
              "ColumnID" : "7f95672b-edec-46ce-9ff3-0cec16b253a7",
              "Code" : "ID",
              "Name" : "主键",
              "MDataType" : "String",
              "Length" : 36,
              "IsRefElement" : true,
              "RefElementID" : "5b693ab4-01ed-42d7-8207-3ab6640f4c1a",
              "EnableRtrim" : true
            }, {
              "ID" : "1b5fe659-1937-4bdc-b83c-716dab5ce703",
              "LabelID" : "StandArdWH_MomProcessCode",
              "ChildAssociations" : [ ],
              "ColumnID" : "1d80ee39-4904-45d3-9989-9b3d7b04557a",
              "Code" : "MomProcessCode",
              "Name" : "工序编码",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "56d0e06b-4a24-45eb-b539-ca1e87bb647e",
              "EnableRtrim" : true
            }, {
              "ID" : "f033f61c-e7b1-4b27-93e4-152a1b534b26",
              "LabelID" : "StandArdWH_MomProcessName",
              "ChildAssociations" : [ ],
              "ColumnID" : "29e33b20-89dd-454c-83a4-74235a963d12",
              "Code" : "MomProcessName",
              "Name" : "工序名称",
              "MDataType" : "String",
              "Length" : 255,
              "IsRefElement" : true,
              "RefElementID" : "f46f1c75-3504-4c61-95a8-8fe27d401566",
              "EnableRtrim" : true
            } ],
            "RefModelID" : "c2744734-4955-46ce-b6fe-f3906d72bbb5",
            "RefModelName" : "标准工序维护",
            "RefModelCode" : "DgYjyStandardProcess",
            "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back",
            "RefObjectID" : "bdb730e5-dbc3-41a8-8e39-0f4f5e421c1a",
            "RefObjectCode" : "DgYjyStandardProcess",
            "RefObjectName" : "标准工序维护",
            "KeyCollection" : [ {
              "RefDataModelName" : "",
              "SourceElement" : "5b693ab4-01ed-42d7-8207-3ab6640f4c1a",
              "SourceElementDisplay" : "主键",
              "TargetElement" : "593ef960-bd5a-489e-af6a-7850ccf3dd62",
              "TargetElementDisplay" : ""
            } ],
            "AssoModelInfo" : {
              "MainObjCode" : "DgYjyStandardProcess",
              "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back.DgYjyStandardProcess"
            }
          } ],
          "ColumnID" : "792fd52e-8da8-4c43-adc2-86d68743aa59",
          "Code" : "StandArdWH",
          "Name" : "标准工序维护",
          "ObjectType" : "Association",
          "MDataType" : "String",
          "Length" : 36,
          "EnableRtrim" : true
        } ],
        "RefObjectName" : "74d82572-4200-45f4-9ed3-d1fc548cdcee",
        "ObjectType" : 1,
        "LogicDeleteControlInfo" : {
          "EnableLogicDelete" : true,
          "LogicDeleteControlElementId" : "0126a2de-7597-4ab1-a968-d2e81295eb6b"
        },
        "ColumnGenerateID" : {
          "ColumnParameters" : [ ],
          "ElementID" : "13d4d642-3daa-4e5c-8866-546ac1424c8e",
          "GenerateType" : "Guid"
        },
        "ContainConstraints" : [ {
          "ID" : "dd68feee-46e3-4806-8ed0-6367b73e90e5",
          "Code" : "check",
          "Name" : "唯一性校验",
          "ConstraintMessage" : "子表不能添加重复的工序名称和工序编码!",
          "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYSYMCJGXWH.DGMOMGLCJGXWHS.check",
          "ElementList" : [ {
            "ID" : "e395927c-80c7-488b-88cb-a41fa233d8cb",
            "LabelID" : "ParentID",
            "ChildAssociations" : [ ],
            "ColumnID" : "49a68e5a-7cac-4136-8c2d-9ff2c13de78e",
            "Code" : "ParentID",
            "Name" : "上级对象主键",
            "MDataType" : "String",
            "Length" : 36,
            "IsRequire" : true,
            "EnableRtrim" : true
          }, {
            "ID" : "0126a2de-7597-4ab1-a968-d2e81295eb6b",
            "LabelID" : "MomDataState",
            "ChildAssociations" : [ ],
            "ColumnID" : "c21d2e39-1e8c-4743-8ce1-44c69939217f",
            "Code" : "MomDataState",
            "Name" : "数据状态(0:有效，1:无效)----",
            "MDataType" : "Boolean",
            "Length" : 1,
            "EnableRtrim" : true
          }, {
            "ID" : "593ef960-bd5a-489e-af6a-7850ccf3dd62",
            "LabelID" : "StandArdWH",
            "ChildAssociations" : [ {
              "ID" : "78a5cdf4-8f9d-44e0-96bf-80aba5694304",
              "RefElementCollection" : [ {
                "ID" : "7604aefe-b381-44e3-9021-5470e66b1d03",
                "LabelID" : "StandArdWH_ID",
                "ChildAssociations" : [ ],
                "ColumnID" : "7f95672b-edec-46ce-9ff3-0cec16b253a7",
                "Code" : "ID",
                "Name" : "主键",
                "MDataType" : "String",
                "Length" : 36,
                "IsRefElement" : true,
                "RefElementID" : "5b693ab4-01ed-42d7-8207-3ab6640f4c1a",
                "EnableRtrim" : true
              }, {
                "ID" : "1b5fe659-1937-4bdc-b83c-716dab5ce703",
                "LabelID" : "StandArdWH_MomProcessCode",
                "ChildAssociations" : [ ],
                "ColumnID" : "1d80ee39-4904-45d3-9989-9b3d7b04557a",
                "Code" : "MomProcessCode",
                "Name" : "工序编码",
                "MDataType" : "String",
                "Length" : 255,
                "IsRefElement" : true,
                "RefElementID" : "56d0e06b-4a24-45eb-b539-ca1e87bb647e",
                "EnableRtrim" : true
              }, {
                "ID" : "f033f61c-e7b1-4b27-93e4-152a1b534b26",
                "LabelID" : "StandArdWH_MomProcessName",
                "ChildAssociations" : [ ],
                "ColumnID" : "29e33b20-89dd-454c-83a4-74235a963d12",
                "Code" : "MomProcessName",
                "Name" : "工序名称",
                "MDataType" : "String",
                "Length" : 255,
                "IsRefElement" : true,
                "RefElementID" : "f46f1c75-3504-4c61-95a8-8fe27d401566",
                "EnableRtrim" : true
              } ],
              "RefModelID" : "c2744734-4955-46ce-b6fe-f3906d72bbb5",
              "RefModelName" : "标准工序维护",
              "RefModelCode" : "DgYjyStandardProcess",
              "RefModelPkgName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back",
              "RefObjectID" : "bdb730e5-dbc3-41a8-8e39-0f4f5e421c1a",
              "RefObjectCode" : "DgYjyStandardProcess",
              "RefObjectName" : "标准工序维护",
              "KeyCollection" : [ {
                "RefDataModelName" : "",
                "SourceElement" : "5b693ab4-01ed-42d7-8207-3ab6640f4c1a",
                "SourceElementDisplay" : "主键",
                "TargetElement" : "593ef960-bd5a-489e-af6a-7850ccf3dd62",
                "TargetElementDisplay" : ""
              } ],
              "AssoModelInfo" : {
                "MainObjCode" : "DgYjyStandardProcess",
                "ModelConfigId" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLYJYJCSJBZGX.DGMOMGLYJYJCSJBZGX.Back.DgYjyStandardProcess"
              }
            } ],
            "ColumnID" : "792fd52e-8da8-4c43-adc2-86d68743aa59",
            "Code" : "StandArdWH",
            "Name" : "标准工序维护",
            "ObjectType" : "Association",
            "MDataType" : "String",
            "Length" : 36,
            "EnableRtrim" : true
          } ]
        } ],
        "BelongModelID" : "a2942c63-db66-4a71-b6a2-e16b23493ac5",
        "Keys" : [ {
          "RefDataModelName" : "",
          "SourceElement" : "e395927c-80c7-488b-88cb-a41fa233d8cb",
          "SourceElementDisplay" : "上级对象主键",
          "TargetElement" : "57940bc0-24de-49f7-9b96-e8df56c2bc3e",
          "TargetElementDisplay" : "主键"
        } ],
        "ParentObjectID" : "986ba920-bbee-4abd-8e6b-189ef02bdb27"
      } ],
      "RefObjectName" : "abc92ab8-bdb9-448d-a171-dbccaec4a135",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "c9fb57b5-1c9b-4d21-880c-6ae524d06087"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "57940bc0-24de-49f7-9b96-e8df56c2bc3e",
        "GenerateType" : "Guid"
      },
      "ContainConstraints" : [ {
        "ID" : "7ecbfb34-909d-4540-bdd4-036fe7121a38",
        "Code" : "check",
        "Name" : "唯一性校验",
        "ConstraintMessage" : "同一行数据不能工序编码和工序名称不能重复!",
        "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back.DGMOMGLHQYSYMCJGXWH.DGMOMGLHQYSYMCJGXWH.check",
        "ElementList" : [ {
          "ID" : "ed5be334-beb4-443c-823c-ca9c8da87d37",
          "LabelID" : "ProcessCode",
          "ChildAssociations" : [ ],
          "ColumnID" : "a724476b-55d8-4f49-87fe-6aba3449db1b",
          "Code" : "ProcessCode",
          "Name" : "工序编码",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "88131abf-d500-4fc1-bb31-8d6a47471ab6",
          "LabelID" : "ProcessName",
          "ChildAssociations" : [ ],
          "ColumnID" : "423b6bb1-8db9-4e02-9700-801adcc16aea",
          "Code" : "ProcessName",
          "Name" : "工序名称",
          "MDataType" : "String",
          "Length" : 360,
          "EnableRtrim" : true
        }, {
          "ID" : "c9fb57b5-1c9b-4d21-880c-6ae524d06087",
          "LabelID" : "MomDataState",
          "ChildAssociations" : [ ],
          "ColumnID" : "9d691d27-1ada-4ab0-8cfd-bf57c43bfa70",
          "Code" : "MomDataState",
          "Name" : "数据状态(0:有效，1:无效)----",
          "MDataType" : "Boolean",
          "Length" : 1,
          "EnableRtrim" : true
        } ]
      } ],
      "BelongModelID" : "a2942c63-db66-4a71-b6a2-e16b23493ac5"
    },
    "Variables" : {
      "ID" : "d09bdf9c-b7b8-42b2-b940-3ba97cdaa014",
      "Code" : "DGMOMGLHQYSYMCJGXWHVariable",
      "Name" : "车间工序维护变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLHQYSYMBZGL.DGMOMGLHQYSYMBZGL.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLHQYSYMBZGL/bo-dgmomglhqysymbzgl-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}