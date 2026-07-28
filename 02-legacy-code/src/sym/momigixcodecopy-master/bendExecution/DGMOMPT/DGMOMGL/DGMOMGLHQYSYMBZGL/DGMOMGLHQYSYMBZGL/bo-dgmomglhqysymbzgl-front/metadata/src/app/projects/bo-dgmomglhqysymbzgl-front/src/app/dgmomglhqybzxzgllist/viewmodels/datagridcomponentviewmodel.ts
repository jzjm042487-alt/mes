
import { Injectable } from '@angular/core';
import { ViewModel, NgCommand } from '@farris/devkit';
import { Observable } from 'rxjs';

@Injectable()
export class DataGridComponentViewmodel extends ViewModel {
    public bindingPath = '/';
    // farrisDataGrid列集合定义 在对应component中赋值
    public dataGridColumns:any;
    // datGrid 列集合名称 用以bindData使用
    public dataGridColumnsName:string;

    public dom = {
  "dataGrid": {
    "type": "DataGrid",
    "resourceId": "dataGrid",
    "visible": {
      "useQuote": false,
      "isExpression": false,
      "value": true
    },
    "id": "dataGrid",
    "size": {},
    "readonly": {
      "useQuote": false,
      "isExpression": false,
      "value": false
    },
    "fields": [
      {
        "type": "GridField",
        "resourceId": "momGroupName_47b969f7_g3ns",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momGroupName_47b969f7_g3ns",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momGroupName",
          "fullPath": "MomGroupName",
          "isExpression": false,
          "value": "momGroupName"
        },
        "dataField": "momGroupName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "小组名称",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momGroupName_47b969f7_brw3",
          "defaultI18nValue": "小组名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momGroupName_47b969f7_brw3",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momGroupName",
            "isExpression": false,
            "value": "momGroupName"
          },
          "disable": false,
          "maxLength": 36,
          "isPassword": false,
          "enableViewPassword": false
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "blur",
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momTeamGroupId_MomTeamGroupId_MomTeamName",
          "fullPath": "MomTeamGroupId.MomTeamGroupId_MomTeamName",
          "isExpression": false,
          "value": "momTeamGroupId_MomTeamGroupId_MomTeamName"
        },
        "dataField": "momTeamGroupId.momTeamGroupId_MomTeamName",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "班组名称",
        "editor": {
          "type": "FarrisComboLookup",
          "isTextArea": true,
          "resourceId": "momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k",
          "defaultI18nValue": "班组名称",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_co2k",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momTeamGroupId_MomTeamGroupId_MomTeamName",
            "fullPath": "MomTeamGroupId.MomTeamGroupId_MomTeamName",
            "isExpression": false,
            "value": "momTeamGroupId_MomTeamGroupId_MomTeamName"
          },
          "disable": false,
          "editable": false,
          "autoWidth": true,
          "idField": "id",
          "valueField": "id",
          "textField": "momTeamName",
          "uri": "DGMOMGLHQYXZBZGL.momTeamGroupId_MomTeamGroupId_MomTeamName",
          "multiSelect": false,
          "displayType": "LOOKUPLIST",
          "mapFields": "{'id':'momTeamGroupId.momTeamGroupId','momTeamName':'momTeamGroupId.momTeamGroupId_MomTeamName','momTeamCode':'momTeamGroupId.momTeamGroupId_MomTeamCode'}",
          "expandLevel": -1,
          "cascadeStatus": "enable"
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_CreatedBy_bd7d990d_x1zz",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedBy_bd7d990d_x1zz",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momCreateEdit_CreatedBy",
          "fullPath": "MomCreateEdit.CreatedBy",
          "isExpression": false,
          "value": "momCreateEdit_CreatedBy"
        },
        "dataField": "momCreateEdit.createdBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "创建人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCreateEdit_CreatedBy_bd7d990d_nqk5",
          "defaultI18nValue": "创建人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_CreatedBy_bd7d990d_nqk5",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_CreatedBy",
            "isExpression": false,
            "value": "momCreateEdit_CreatedBy"
          },
          "disable": false,
          "maxLength": 256,
          "isPassword": false,
          "enableViewPassword": false
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momIsDefaultTeam_53efe74c_3vvd",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momIsDefaultTeam_53efe74c_3vvd",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": false
        },
        "binding": {
          "type": "Form",
          "path": "momIsDefaultTeam",
          "fullPath": "MomIsDefaultTeam",
          "isExpression": false,
          "value": "momIsDefaultTeam"
        },
        "dataField": "momIsDefaultTeam",
        "dataType": "enum",
        "multiLanguage": false,
        "caption": "是否为默认小组",
        "editor": {
          "type": "ComboList",
          "isTextArea": true,
          "resourceId": "momIsDefaultTeam_53efe74c_fy9f",
          "defaultI18nValue": "是否为默认小组",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momIsDefaultTeam_53efe74c_fy9f",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momIsDefaultTeam",
            "fullPath": "MomIsDefaultTeam",
            "isExpression": false,
            "value": "momIsDefaultTeam"
          },
          "disable": false,
          "editable": false,
          "idField": "value",
          "textField": "name",
          "multiSelect": false,
          "valueChanged": "this.viewModel.momIsDefaultTeamValueChanged($event)",
          "data": [
            {
              "name": "否",
              "value": "0"
            },
            {
              "name": "是",
              "value": "1"
            }
          ],
          "autoWidth": true
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "enumData": [
          {
            "name": "否",
            "value": "0"
          },
          {
            "name": "是",
            "value": "1"
          }
        ],
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "updateOn": "change",
        "formatter": {
          "type": "enum"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_CreatedOn_bd7d990d_4etj",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_CreatedOn_bd7d990d_4etj",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momCreateEdit_CreatedOn",
          "fullPath": "MomCreateEdit.CreatedOn",
          "isExpression": false,
          "value": "momCreateEdit_CreatedOn"
        },
        "dataField": "momCreateEdit.createdOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "创建时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "创建时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "momCreateEdit_CreatedOn_bd7d990d_d7bs",
          "defaultI18nValue": "创建时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_CreatedOn_bd7d990d_d7bs",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_CreatedOn",
            "isExpression": false,
            "value": "momCreateEdit_CreatedOn"
          }
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_LastChangedBy_bd7d990d_c7vk",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedBy_bd7d990d_c7vk",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momCreateEdit_LastChangedBy",
          "fullPath": "MomCreateEdit.LastChangedBy",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedBy"
        },
        "dataField": "momCreateEdit.lastChangedBy",
        "dataType": "string",
        "multiLanguage": false,
        "caption": "最后修改人",
        "editor": {
          "type": "TextBox",
          "isTextArea": true,
          "resourceId": "momCreateEdit_LastChangedBy_bd7d990d_bc58",
          "defaultI18nValue": "最后修改人",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedBy_bd7d990d_bc58",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_LastChangedBy",
            "isExpression": false,
            "value": "momCreateEdit_LastChangedBy"
          },
          "disable": false,
          "maxLength": 256,
          "isPassword": false,
          "enableViewPassword": false
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "formatter": {
          "type": "none"
        }
      },
      {
        "type": "GridField",
        "resourceId": "momCreateEdit_LastChangedOn_bd7d990d_mlok",
        "visible": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "id": "momCreateEdit_LastChangedOn_bd7d990d_mlok",
        "size": {
          "width": 120
        },
        "readonly": {
          "useQuote": false,
          "isExpression": false,
          "value": true
        },
        "binding": {
          "type": "Form",
          "path": "momCreateEdit_LastChangedOn",
          "fullPath": "MomCreateEdit.LastChangedOn",
          "isExpression": false,
          "value": "momCreateEdit_LastChangedOn"
        },
        "dataField": "momCreateEdit.lastChangedOn",
        "dataType": "datetime",
        "multiLanguage": false,
        "caption": "最后修改时间",
        "editor": {
          "type": "EditableField",
          "disable": false,
          "editable": true,
          "dateRange": false,
          "showTime": true,
          "title": "最后修改时间",
          "showType": 1,
          "locale": "zh-cn",
          "dateFormat": "yyyy-MM-dd HH:mm:ss",
          "placeHolder": "",
          "linkedLabelEnabled": false,
          "disableDates": [],
          "returnType": "Date",
          "useDefault": false,
          "showWeekNumbers": false,
          "dateRangeDatesDelimiter": "~",
          "shortcuts": [],
          "returnFormat": "yyyy-MM-dd HH:mm:ss",
          "titleWidth": null,
          "localization": false,
          "isTextArea": true,
          "resourceId": "momCreateEdit_LastChangedOn_bd7d990d_bbdn",
          "defaultI18nValue": "最后修改时间",
          "visible": {
            "useQuote": false,
            "isExpression": false,
            "value": true
          },
          "id": "momCreateEdit_LastChangedOn_bd7d990d_bbdn",
          "size": {},
          "readonly": {
            "useQuote": false,
            "isExpression": false,
            "value": false
          },
          "binding": {
            "type": "Form",
            "path": "momCreateEdit_LastChangedOn",
            "isExpression": false,
            "value": "momCreateEdit_LastChangedOn"
          }
        },
        "draggable": false,
        "frozen": "none",
        "sortable": true,
        "resizeable": true,
        "aggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "groupAggregate": {
          "type": "none",
          "formatter": {
            "type": "none"
          }
        },
        "linkedLabelEnabled": false,
        "formatter": {
          "type": "date",
          "dateFormat": "yyyy-MM-dd HH:mm:ss"
        }
      }
    ],
    "multiSelect": true,
    "editable": "viewModel.stateMachine['editable']",
    "showLineNumber": false,
    "lineNumberTitle": "#",
    "groupTotalText": "Total",
    "filterable": false,
    "groupable": false,
    "rowClass": ""
  }
};
    @NgCommand({
        name: 'ChangePage1',
        params: {
            loadCommandName: 'Load1',
            loadCommandFrameId: '#{root-component}'
        },
        paramDescriptions: {
            loadCommandName: { type: 'string' },
            loadCommandFrameId: { type: 'string' }
        }
    })
    public ChangePage1(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dataGridBeforeSelect',
        params: {
            is: '{DATA~/#{data-grid-component}/momGroupName}'
        }
    })
    public dataGridBeforeSelect(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'dataGridRowClick',
        params: {
            mainId: '{DATA~/#{root-component}/id}'
        },
        paramDescriptions: {
            mainId: { type: 'any' }
        }
    })
    public dataGridRowClick(commandParam?: any): Observable<any> { return; }

    @NgCommand({
        name: 'momIsDefaultTeamValueChanged',
        params: {
            val: '{DATA~/#{data-grid-component}/momIsDefaultTeam}'
        },
        paramDescriptions: {
            val: { type: 'any' }
        }
    })
    public momIsDefaultTeamValueChanged(commandParam?: any): Observable<any> { return; }

}