
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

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

import { Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodel } from '../../viewmodels/dgmomglsymydyszmxcomponentviewmodel';
import { Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZRepository } from '../../models/dgmomglsymydyszrepository';
import { Modalcontainer1186ydyszwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodelForm } from '../../viewmodels/form/dgmomglsymydyszmxcomponentviewmodelform';
import { Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglsymydyszmxcomponentviewmodeluistate';
import { Modalcontainer1186ydyszwhdgmomglsymydyszmxAddItem1Handler } from '../../viewmodels/handlers/dgmomglsymydyszmxadditem1handler';
import { Modalcontainer1186ydyszwhdgmomglsymydyszmxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglsymydyszmxremoveitem1handler';
import { Modalcontainer1186ydyszwhrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';

@Component({
    selector: 'app-dgmomglsymydyszmxcomponent',
    templateUrl: './dgmomglsymydyszmxcomponent.html',
    styleUrls: ['./dgmomglsymydyszmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'YDYSZWH-al2l-component_ydyszwh_dgmomglsymydyszmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZRepository },
        Modalcontainer1186ydyszwhLangService,
        { provide: NAMESPACE, useValue: 'YDYSZWH-al2l-component_ydyszwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1186ydyszwhdgmomglsymydyszmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1186ydyszwhdgmomglsymydyszmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1186ydyszwhrootviewmodelbatchDelete1Handler, multi: true },
]
})
export class Modalcontainer1186ydyszwhDgmomglsymydyszmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglsymydyszmxDataGrid')
    dataGrid_dgmomglsymydyszmxDataGrid: DatagridComponent;
    dataGrid_dgmomglsymydyszmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1186ydyszwhLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglsymydyszmxDataGrid);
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
        this.dataGrid_dgmomglsymydyszmxColumns =[
            [
                {
                    id: 'momEquipmentName_ea58a912_8mr0',
                    field: 'momEquipmentName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1186_ydyszwh_momEquipmentName_ea58a912_8mr0", this.lang, "设备名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momEquipmentName_ea58a912_vkn8","title":"设备名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momOriginalValue_f8699d4f_h5ij',
                    field: 'momOriginalValue',
                    width: 120,
                    title: this.langService.transform("modalcontainer_1186_ydyszwh_momOriginalValue_f8699d4f_h5ij", this.lang, "原始值"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momOriginalValue_f8699d4f_3lwd","title":"原始值","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglsymydyszmxColumns= this.dataGrid_dgmomglsymydyszmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglsymydyszmxColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    dataGrid_dgmomglsymydyszmxlineNumberTitle = this.langService.transform("modalcontainer_1186_ydyszwh_DataGrid/dataGrid_dgmomglsymydyszmx/lineNumberTitle", this.lang, "");
}