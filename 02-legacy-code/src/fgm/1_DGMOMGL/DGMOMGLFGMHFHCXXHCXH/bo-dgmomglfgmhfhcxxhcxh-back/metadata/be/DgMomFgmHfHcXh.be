{
  "Header" : {
    "Code" : "DgMomFgmHfHcXh",
    "Type" : "GSPBusinessEntity",
    "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
    "CertId" : null,
    "Name" : "焊缝焊材消耗信息BE",
    "FileName" : "DgMomFgmHfHcXh.be",
    "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4",
    "Language" : null,
    "Extendable" : false,
    "ID" : "ad1ce530-9a8f-40da-9cf3-f9b2bbdda395",
    "IsTranslating" : false
  },
  "Refs" : [ {
    "DependentMetadata" : {
      "ID" : "a94626fa-a565-42c1-9c90-4218000184d4",
      "CertId" : null,
      "NameSpace" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
      "Code" : "DgMomFgmHfHcXh.be",
      "Name" : "DgMomFgmHfHcXh.be",
      "Type" : "ResourceMetadata",
      "BizobjectID" : "a05c3e98-5052-fad8-bb5c-4327c86b79f4"
    }
  } ],
  "Content" : {
    "ID" : "ad1ce530-9a8f-40da-9cf3-f9b2bbdda395",
    "Code" : "DgMomFgmHfHcXh",
    "Name" : "焊缝焊材消耗信息BE",
    "GeneratingAssembly" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back",
    "IsUseNamespaceConfig" : true,
    "VersionControlInfo" : {
      "VersionControlElementId" : "77e624fd-cc05-41ba-b69b-1433ccb4bce4"
    },
    "IsSimplifyGen" : true,
    "MainObject" : {
      "ID" : "79241455-41b9-4164-8c71-1f52941ed5da",
      "Code" : "DgMomFgmHfHcXh",
      "Name" : "焊缝焊材消耗信息BE",
      "I18nResourceInfoPrefix" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back.DgMomFgmHfHcXh.DgMomFgmHfHcXh",
      "ContainElements" : [ {
        "ID" : "25eb1d4b-5c5d-4321-a081-879842bd8c5b",
        "LabelID" : "ID",
        "ChildAssociations" : [ ],
        "ColumnID" : "79c25a25-245d-4495-88cf-e84c84e9467d",
        "Code" : "ID",
        "Name" : "主键",
        "MDataType" : "String",
        "Length" : 36,
        "IsRequire" : true,
        "EnableRtrim" : true
      }, {
        "ID" : "77e624fd-cc05-41ba-b69b-1433ccb4bce4",
        "LabelID" : "Version",
        "ChildAssociations" : [ ],
        "ColumnID" : "31d02586-efe4-45e6-9a2d-b19e1b687436",
        "Code" : "Version",
        "Name" : "版本",
        "MDataType" : "DateTime",
        "EnableRtrim" : true
      }, {
        "ID" : "99cd6017-cf83-4f30-9233-b648b79cacc7",
        "LabelID" : "Bjguid",
        "ChildAssociations" : [ ],
        "ColumnID" : "db89a211-1772-4131-b6fa-227befc74059",
        "Code" : "Bjguid",
        "Name" : "部件guid",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "bd0a4625-05fc-4047-9ec1-0056b4a6df20",
        "LabelID" : "Fileguid",
        "ChildAssociations" : [ ],
        "ColumnID" : "65d2c0b5-c482-4145-b6e1-458cd8ea82a8",
        "Code" : "Fileguid",
        "Name" : "capp工艺文件guid",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "b031cd5e-77ef-458c-9dce-0c949876d27e",
        "LabelID" : "Fileid",
        "ChildAssociations" : [ ],
        "ColumnID" : "92b48bea-4b7c-42fa-9e42-33b454941b5f",
        "Code" : "Fileid",
        "Name" : "capp工艺文件id",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "f43b9428-72e9-4637-babd-12e91435f791",
        "LabelID" : "Code",
        "ChildAssociations" : [ ],
        "ColumnID" : "73ad5a63-727f-44db-b291-295e8c143fd4",
        "Code" : "Code",
        "Name" : "capp工艺文件代号",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "f98313f4-99f2-4d19-a3d1-d758694f4490",
        "LabelID" : "Capprevision",
        "ChildAssociations" : [ ],
        "ColumnID" : "a1de3c49-1e49-41f2-937d-1660c9b4a9e9",
        "Code" : "Capprevision",
        "Name" : "capp工艺文件版本",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "66210a8d-6557-44b1-a6de-86beb526fc63",
        "LabelID" : "Ssljguid",
        "ChildAssociations" : [ ],
        "ColumnID" : "ae519b72-cf23-46f5-a9e4-e0080b7abbb2",
        "Code" : "Ssljguid",
        "Name" : "所属零件guid",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "704d13bd-746f-434a-b9b3-058bf89ad644",
        "LabelID" : "Ssljdh",
        "ChildAssociations" : [ ],
        "ColumnID" : "60391f85-6014-402d-8bc0-9e13b4ace627",
        "Code" : "Ssljdh",
        "Name" : "所属零件代号",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "86cca922-5b73-47c9-8962-4312febc50da",
        "LabelID" : "Ssljbb",
        "ChildAssociations" : [ ],
        "ColumnID" : "0e9008db-b996-4115-a894-23eb8bbd7e55",
        "Code" : "Ssljbb",
        "Name" : "所属零件版本",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "1edf969b-c3cd-4dc7-afe5-4b185eaa5c50",
        "LabelID" : "Ssbjguid",
        "ChildAssociations" : [ ],
        "ColumnID" : "8ea732ed-035a-4ff3-b2e8-9282082bd5b7",
        "Code" : "Ssbjguid",
        "Name" : "所属部件guid",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "e60ba7e3-e1ce-458d-a2fe-25db38fb7bb4",
        "LabelID" : "Ssbjdh",
        "ChildAssociations" : [ ],
        "ColumnID" : "f2347463-7af8-41ed-a1fe-0e7d6ec6199c",
        "Code" : "Ssbjdh",
        "Name" : "所属部件代号",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "8e473960-810d-460e-81a8-63ab6e3a2e41",
        "LabelID" : "Ssbjbb",
        "ChildAssociations" : [ ],
        "ColumnID" : "b8a4aca6-de45-4700-abb5-840529224030",
        "Code" : "Ssbjbb",
        "Name" : "所属部件版本",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3916f331-8ae5-4d4f-a49d-5c7736d2f24d",
        "LabelID" : "Ljqdth",
        "ChildAssociations" : [ ],
        "ColumnID" : "089ed8cf-f22b-48b2-95c6-da356bfba28a",
        "Code" : "Ljqdth",
        "Name" : "零件清单图号",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "0ab3ad96-c28c-4efc-b046-0156be985683",
        "LabelID" : "Ljqdmc",
        "ChildAssociations" : [ ],
        "ColumnID" : "89c8c06c-6b12-4199-81c6-25dc1a29328a",
        "Code" : "Ljqdmc",
        "Name" : "零件清单名称",
        "MDataType" : "String",
        "Length" : 500,
        "EnableRtrim" : true
      }, {
        "ID" : "25c9532f-9873-418d-9cab-16a8a48b7de7",
        "LabelID" : "Bb",
        "ChildAssociations" : [ ],
        "ColumnID" : "c1061865-9a64-4bdf-8fbe-f4050de4bde0",
        "Code" : "Bb",
        "Name" : "版本111111",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "c71d68da-6b4d-4e08-82fd-2bd045af6f9d",
        "LabelID" : "Xdh",
        "ChildAssociations" : [ ],
        "ColumnID" : "abb4f58b-5c4a-45fa-9ac0-5d78d1c35a1d",
        "Code" : "Xdh",
        "Name" : "修订号",
        "MDataType" : "String",
        "Length" : 36,
        "EnableRtrim" : true
      }, {
        "ID" : "137dd871-0274-4c25-8813-98996de6c39f",
        "LabelID" : "Xh",
        "ChildAssociations" : [ ],
        "ColumnID" : "90fa7957-cb07-4fd3-a875-a5d0d631a656",
        "Code" : "Xh",
        "Name" : "序号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "6dc1d0f6-70d9-468f-8734-d240ff2f0b5d",
        "LabelID" : "Bh",
        "ChildAssociations" : [ ],
        "ColumnID" : "efda4cb6-72bc-4498-90f3-a122d6a1bf92",
        "Code" : "Bh",
        "Name" : "编号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "d05f4ac8-9044-4131-82b6-554432b30497",
        "LabelID" : "Hfbm",
        "ChildAssociations" : [ ],
        "ColumnID" : "15aaa381-1b8a-43c2-8bc1-5e3e33737714",
        "Code" : "Hfbm",
        "Name" : "焊缝编码",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "74150f66-a926-4f1f-b149-d4201dbbb5e0",
        "LabelID" : "Ljth1",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba498637-976c-48d8-94f1-833ceeccb9c8",
        "Code" : "Ljth1",
        "Name" : "零件图号1",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "86b048d9-ef18-449d-b026-4cfe9cfb77ab",
        "LabelID" : "Ljth2",
        "ChildAssociations" : [ ],
        "ColumnID" : "e40001ef-186e-4b75-a66b-ec0721a7d29c",
        "Code" : "Ljth2",
        "Name" : "零件图号2",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "ed69a1d7-4f5c-4ffd-b393-059e9305d154",
        "LabelID" : "Hjff",
        "ChildAssociations" : [ ],
        "ColumnID" : "4b870ccb-26f2-4a92-bf92-2d4798f214bf",
        "Code" : "Hjff",
        "Name" : "焊接方法",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "b59d667e-ea61-4c3e-9435-b7f5fa4839cd",
        "LabelID" : "Hflx",
        "ChildAssociations" : [ ],
        "ColumnID" : "ca082e46-b115-4ebc-b85a-caeec2ee7da0",
        "Code" : "Hflx",
        "Name" : "焊缝类型",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "2ecca916-2d15-46d6-8efe-aa08d7762eb8",
        "LabelID" : "Hcmc",
        "ChildAssociations" : [ ],
        "ColumnID" : "4fe9ccbb-fe2f-47fd-9e57-e11fd41e7529",
        "Code" : "Hcmc",
        "Name" : "焊材名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "62de3a2d-4be6-45ac-b77d-b1d417efc788",
        "LabelID" : "Hcph",
        "ChildAssociations" : [ ],
        "ColumnID" : "ba8f5c7a-8c31-4821-9920-5fa3793d6055",
        "Code" : "Hcph",
        "Name" : "焊材牌号",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "1a9c8714-7e03-4bf2-9037-27636df6ceee",
        "LabelID" : "Hcgg",
        "ChildAssociations" : [ ],
        "ColumnID" : "532ed25f-e814-4ca1-8ff6-b9406b804e1f",
        "Code" : "Hcgg",
        "Name" : "焊材规格",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "531bf00d-a5e8-4e47-b406-4bdb8d0d7c2f",
        "LabelID" : "Hcde",
        "ChildAssociations" : [ ],
        "ColumnID" : "8624c969-a5c8-4b64-a145-e4f78be06918",
        "Code" : "Hcde",
        "Name" : "焊材定额",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "6aa650ed-799c-4a87-85b1-312d13dfbfd4",
        "LabelID" : "Cj",
        "ChildAssociations" : [ ],
        "ColumnID" : "68fd4cb9-a73e-4816-8e10-d39c4bc6a26c",
        "Code" : "Cj",
        "Name" : "车间",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "c0ac7c18-c346-4f3c-997d-ef5e71d76444",
        "LabelID" : "Wjmc",
        "ChildAssociations" : [ ],
        "ColumnID" : "2c111333-6b59-4137-afdb-3666246be34e",
        "Code" : "Wjmc",
        "Name" : "文件名称",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "b0e2d02d-8a46-46ca-885d-4d52ece586db",
        "LabelID" : "CreateUser",
        "ChildAssociations" : [ ],
        "ColumnID" : "0fde17d2-ff8a-4887-8460-f4116111e1a8",
        "Code" : "CreateUser",
        "Name" : "创建人",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "58105418-0c33-4810-82cc-3b361c15a082",
        "LabelID" : "CreateDate",
        "ChildAssociations" : [ ],
        "ColumnID" : "43c89bb1-e8ee-40a3-801c-91b0e3d0ad09",
        "Code" : "CreateDate",
        "Name" : "创建时间",
        "MDataType" : "Date",
        "EnableRtrim" : true
      }, {
        "ID" : "462134d0-bfb7-45cd-8bd3-702945e1a5bb",
        "LabelID" : "ModifyUser",
        "ChildAssociations" : [ ],
        "ColumnID" : "07124977-d27e-470c-b8b0-1d2361ad1317",
        "Code" : "ModifyUser",
        "Name" : "修改人",
        "MDataType" : "String",
        "Length" : 360,
        "EnableRtrim" : true
      }, {
        "ID" : "47e18bc6-1cdf-4b0d-bccb-0217e8d9b188",
        "LabelID" : "ModifyDate",
        "ChildAssociations" : [ ],
        "ColumnID" : "b8e58fbe-9a84-4334-af24-7b468ea5ff7d",
        "Code" : "ModifyDate",
        "Name" : "修改时间",
        "MDataType" : "Date",
        "EnableRtrim" : true
      }, {
        "ID" : "a4ca8e48-9650-4c8f-bd16-f301354b8d0c",
        "LabelID" : "MomBy1",
        "ChildAssociations" : [ ],
        "ColumnID" : "5d76a096-e185-493f-8eee-abcc87d26434",
        "Code" : "MomBy1",
        "Name" : "备用字段1（解析状态）",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d5522c2f-d40b-4eb6-85db-b81ed489d0a5",
        "LabelID" : "MomBy2",
        "ChildAssociations" : [ ],
        "ColumnID" : "7e4bf476-c745-4c88-b041-94cb7c65e195",
        "Code" : "MomBy2",
        "Name" : "备用字段2",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "bfe9a554-292f-4a05-8e82-8c5ef3ed4a0b",
        "LabelID" : "MomBy3",
        "ChildAssociations" : [ ],
        "ColumnID" : "e94f3b75-9d63-4763-adb7-da6852c7bc59",
        "Code" : "MomBy3",
        "Name" : "备用字段3",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "6c208bef-c6d6-4ebb-a54c-fe9ff52a564d",
        "LabelID" : "MomBy4",
        "ChildAssociations" : [ ],
        "ColumnID" : "f889ec4a-48fe-4b83-90c5-47d67720b6fd",
        "Code" : "MomBy4",
        "Name" : "备用字段4",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "f14d3888-1db0-440f-9b0f-291a4185bc63",
        "LabelID" : "MomBy5",
        "ChildAssociations" : [ ],
        "ColumnID" : "3eeb3b38-aa39-4409-9436-981b777efc59",
        "Code" : "MomBy5",
        "Name" : "备用字段5",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "89277c79-05ed-4b50-b8ad-a5eb6bfb6121",
        "LabelID" : "MomBy6",
        "ChildAssociations" : [ ],
        "ColumnID" : "fc791998-0bbb-4b41-9a15-ad01a718f975",
        "Code" : "MomBy6",
        "Name" : "备用字段6",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "965f6eb8-4482-48ef-859c-7d9b5ad887a8",
        "LabelID" : "MomBy7",
        "ChildAssociations" : [ ],
        "ColumnID" : "8e715503-7638-44a1-9a3f-f7cccd277e20",
        "Code" : "MomBy7",
        "Name" : "备用字段7",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "3d43a852-730d-427a-b2f3-170e42ed37ed",
        "LabelID" : "MomBy8",
        "ChildAssociations" : [ ],
        "ColumnID" : "b9a93136-85a5-48b2-b3c0-e928ee86fce2",
        "Code" : "MomBy8",
        "Name" : "备用字段8",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "d7549143-712c-431c-9c51-24271ffd1fbf",
        "LabelID" : "MomBy9",
        "ChildAssociations" : [ ],
        "ColumnID" : "b9d05202-bdd6-44b1-9ccf-5bb857e9d677",
        "Code" : "MomBy9",
        "Name" : "备用字段9",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "de69977a-0c1d-4726-bebf-7af420360840",
        "LabelID" : "MomBy10",
        "ChildAssociations" : [ ],
        "ColumnID" : "3dda8abc-32bd-463f-9ba0-856ec65184a3",
        "Code" : "MomBy10",
        "Name" : "备用字段10",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      }, {
        "ID" : "6302d547-09f6-47f8-b4c3-6390c7ac4929",
        "LabelID" : "MomDataState",
        "ChildAssociations" : [ ],
        "ColumnID" : "006a2a7a-93cd-4d0a-8a67-aca440d99c9e",
        "Code" : "MomDataState",
        "Name" : "数据状态(0:有效，1:无效)",
        "MDataType" : "Boolean",
        "Length" : 1,
        "EnableRtrim" : true
      }, {
        "ID" : "9dd30575-96fa-44e0-82ec-5dfd2bb9ffe4",
        "LabelID" : "Workshopld",
        "ChildAssociations" : [ ],
        "ColumnID" : "4966512c-d5fd-4a48-87c0-5f65b058f988",
        "Code" : "Workshopld",
        "Name" : "数据所属车间",
        "MDataType" : "String",
        "Length" : 255,
        "EnableRtrim" : true
      } ],
      "RefObjectName" : "34bee3a6-0773-4efc-8612-e2977fca71ca",
      "LogicDeleteControlInfo" : {
        "EnableLogicDelete" : true,
        "LogicDeleteControlElementId" : "6302d547-09f6-47f8-b4c3-6390c7ac4929"
      },
      "ColumnGenerateID" : {
        "ColumnParameters" : [ ],
        "ElementID" : "25eb1d4b-5c5d-4321-a081-879842bd8c5b",
        "GenerateType" : "Guid"
      },
      "BelongModelID" : "ad1ce530-9a8f-40da-9cf3-f9b2bbdda395"
    },
    "Variables" : {
      "ID" : "2abdbbb7-9cbf-4851-bf82-98601d549b44",
      "Code" : "DgMomFgmHfHcXhVariable",
      "Name" : "焊缝焊材消耗信息BE变量",
      "I18nResourceInfoPrefix" : ""
    },
    "ComponentAssemblyName" : "Inspur.GS.DGMOMPT.DGMOMGL.DGMOMGLFGMHFHCXXHCXH.DGMOMGLFGMHFHCXXHCXH.Back"
  },
  "ExtendRule" : null,
  "RelativePath" : "DGMOMPT/DGMOMGL/DGMOMGLFGMHFHCXXHCXH/bo-dgmomglfgmhfhcxxhcxh-back/metadata/be",
  "ExtendProperty" : "{\"enableEntryBills\":false}",
  "Extended" : false,
  "PreviousVersion" : null,
  "Version" : null,
  "Properties" : null
}