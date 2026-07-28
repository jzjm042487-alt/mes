
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { EditorTypes } from '@farris/ui-datagrid-editors';
import { CalculationType, DatagridComponent, GRID_SETTINGS_HTTP } from '@farris/ui-datagrid';
import { CommonUtils } from '@farris/ui-common';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel } from '../../viewmodels/pictureaftermf83componentviewmodel';
import { Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository } from '../../models/dgmomglsymwtqdfk104repository';
import { Modalcontainer8015wtqdfkwh104LangService } from '../../lang/lang-pipe';

import { Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodelForm } from '../../viewmodels/form/pictureaftermf83componentviewmodelform';
import { Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodelUIState } from '../../viewmodels/uistate/pictureaftermf83componentviewmodeluistate';
import { Modalcontainer8015wtqdfkwh104picturebeforeRemoveItem1Handler } from '../../viewmodels/handlers/picturebeforeremoveitem1handler';
import { Modalcontainer8015wtqdfkwh104pictureaftermf83componentviewmodelAddItem1Handler } from '../../viewmodels/handlers/pictureaftermf83componentviewmodeladditem1handler';
import { Modalcontainer8015wtqdfkwh104rootBatchDelete2Handler } from '../../viewmodels/handlers/rootbatchdelete2handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-pictureaftermf83component',
    templateUrl: './pictureaftermf83component.html',
    styleUrls: ['./pictureaftermf83component.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'WTQDFKWH104-kaj7-component_wtqdfkwh104_pictureafter-mf83-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository },
        Modalcontainer8015wtqdfkwh104LangService,
        { provide: NAMESPACE, useValue: 'WTQDFKWH104-kaj7-component_wtqdfkwh104' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104picturebeforeRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104pictureaftermf83componentviewmodelAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootBatchDelete2Handler, multi: true },
        ]
})
export class Modalcontainer8015wtqdfkwh104PictureafterMf83Component extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('pictureafter_mf83_dataGridDataGrid')
    pictureafter_mf83_dataGridDataGrid: DatagridComponent;
    pictureafter_mf83_dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8015wtqdfkwh104LangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private farrisGridUtils: CommonUtils,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusGridCell(verifyInformations, this.pictureafter_mf83_dataGridDataGrid);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.pictureafter_mf83_dataGridColumns =[
            [
                {
                    id: 'fileInfo_FileName_1e823603_lent',
                    field: 'fileInfo.fileName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_fileInfo_FileName_1e823603_lent", this.lang, "附件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"fileInfo_FileName_1e823603_sg6m","title":"附件名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":128}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'fileInfo_FileSize_1e823603_wztd',
                    field: 'fileInfo.fileSize',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_fileInfo_FileSize_1e823603_wztd", this.lang, "附件大小"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"fileInfo_FileSize_1e823603_50nv","title":"附件大小","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":8,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"number","options":{"precision":8,"thousand":",","decimal":"."}}
                },
                {
                    id: 'fileInfo_FileCreateTime_1e823603_59bh',
                    field: 'fileInfo.fileCreateTime',
                    width: 120,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_fileInfo_FileCreateTime_1e823603_59bh", this.lang, "附件上传时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"fileInfo_FileCreateTime_1e823603_s60x","title":"附件上传时间","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","format":"yyyy-MM-dd","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1,"firstDayOfWeek":"mo"}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                }
            ]
        ]; 
        this.viewModel.pictureafter_mf83_dataGridColumns= this.pictureafter_mf83_dataGridColumns;
        this.viewModel.dataGridColumnsName= "pictureafter_mf83_dataGridColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.farrisGridUtils = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    pictureafter_mf83_dataGridlineNumberTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_DataGrid/pictureafter-mf83-dataGrid/lineNumberTitle", this.lang, "");
}