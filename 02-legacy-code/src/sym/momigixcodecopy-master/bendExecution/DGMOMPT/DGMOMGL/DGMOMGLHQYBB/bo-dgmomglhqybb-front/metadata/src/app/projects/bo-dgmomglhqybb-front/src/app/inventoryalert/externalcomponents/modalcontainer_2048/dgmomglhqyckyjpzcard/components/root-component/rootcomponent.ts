
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { Modalcontainer2048dgmomglhqyckyjpzcardEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository } from '../../models/dgmomglhqykcyjpzrepository';
import { Modalcontainer2048dgmomglhqyckyjpzcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer2048dgmomglhqyckyjpzcardLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardSave1Handler } from '../../viewmodels/handlers/save1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardCancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardrootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardrootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardquerySchemeOnQueryHandler } from '../../viewmodels/handlers/queryschemeonqueryhandler';
import { DGMOMGLHQYCKYJPZCardFrmControllerService as DGMOMGLHQYCKYJPZCardFrmControllerService1 } from '../../services/dgmomglhqyckyjpzcard_frm_controller';
import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZProxy } from '../../models/dgmomglhqykcyjpzproxy';

@Component({
    selector: 'app-dgmomglhqyckyjpzcard5174componentdgmomglhqyckyjpzcardrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository },
        Modalcontainer2048dgmomglhqyckyjpzcardLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodelUIState },
        DGMOMGLHQYCKYJPZCardFrmControllerService1,
        FrameworkSessionService,
        UriService,
        Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZProxy,
        Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository,
        { provide: ViewModel, useClass: Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer2048dgmomglhqyckyjpzcardEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer2048dgmomglhqyckyjpzcardLangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardCancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardrootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardrootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardquerySchemeOnQueryHandler, multi: true },
]
})
export class Modalcontainer2048dgmomglhqyckyjpzcardRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer2048dgmomglhqyckyjpzcardRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2048dgmomglhqyckyjpzcardLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private frameworkService: FrameworkService,
        private applicationParamsService: ApplicationParamService,
        private verifyService: VerifyDetailService,
        private stateMachine: StateMachine,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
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
        this.viewModel.verifycationChanged.subscribe((verifyInformations) => {
            if (verifyInformations.length) {
                this.verifyService.createVerify({
                    'parent': this.rootElement,
                    'verifyList': verifyInformations,
                    'showType': 'all',
                    'showList': true
                });
            } else {
                this.verifyService.clear();
            }
        });
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-save': !this.viewModel.stateMachine['canSave'],
                'button-cancel': !this.viewModel.stateMachine['canCancel'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': false,
            'button-edit': true,
            'button-save': true,
            'button-cancel': true,
            'button-delete': true,
        }
            this.pageHeaderToolbarToolbarItemsVisibleStates.next(pageHeaderToolbarToolbarItemsvisibleStates);
    });

        this.pageHeaderToolbarToolbarItems.forEach((toolbarItem) => {
            
            const transformText = this.langService.transform(toolbarItem.resourceId, this.lang, toolbarItem.text);
            if (transformText) {
                toolbarItem.text = transformText;
            }
        });
        this.applicationParamsService.parseParams(this.route, this.frameworkService, this.viewModel, () => {
            this.onFormLoad();
        })
                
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
        
        this.frameworkService = null;
        this.applicationParamsService = null;
        this.verifyService.clear();
        this.verifyService = null;
        this.stateMachine = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
        this.viewModel.Load1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_2048_dgmomglhqyckyjpzcard_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.Save1(args);
                this.trigger('saveclick');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeContainerB4ra = {
        position: 'inHead',
        contents: [
        ]
    }
    Sectionqueryschemecontainerb4raMainTitle = this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_Section/query-scheme-container-b4ra/mainTitle", this.lang, "");
    Sectionqueryschemecontainerb4raSubTitle = this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_Section/query-scheme-container-b4ra/subTitle", this.lang, "");
    QuerySolutionqueryschemeb4ra = this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_query-scheme-b4ra", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemeb4ra = [
        {
            "id": "0d819bdc-798c-431c-bcb2-342650626c76",
            "labelCode": "MomConfigurationState",
            "code": "MomConfigurationState",
            "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76", this.lang, "配置状态"),
            "placeHolder": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/control/enumValues/0", this.lang, "未配置")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/control/enumValues/1", this.lang, "已配置")
                    }]
            }
        },
        {
            "id": "d9c8240c-ec01-461f-b22d-780748b052c1",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d9c8240c-ec01-461f-b22d-780748b052c1", this.lang, "牌号"),
            "placeHolder": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d9c8240c-ec01-461f-b22d-780748b052c1/placeHolder", this.lang, ""),
            "control": {"id":"d9c8240c-ec01-461f-b22d-780748b052c1","controltype":"text","require":false}
        },
        {
            "id": "d4d5c163-207b-4671-82a0-835639f6da58",
            "labelCode": "MomWareHouseId.MomWareHouseId",
            "code": "MomWareHouseId",
            "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d4d5c163-207b-4671-82a0-835639f6da58", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d4d5c163-207b-4671-82a0-835639f6da58/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYKCYJPZ.momWareHouseId",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        }]
    presetFieldConfigsqueryschemeb4ra = [
        {
            "id": "d4d5c163-207b-4671-82a0-835639f6da58",
            "labelCode": "MomWareHouseId.MomWareHouseId",
            "code": "MomWareHouseId",
            "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d4d5c163-207b-4671-82a0-835639f6da58", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d4d5c163-207b-4671-82a0-835639f6da58/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLHQYKCYJPZ.momWareHouseId",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "0d819bdc-798c-431c-bcb2-342650626c76",
            "labelCode": "MomConfigurationState",
            "code": "MomConfigurationState",
            "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76", this.lang, "配置状态"),
            "placeHolder": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/control/enumValues/0", this.lang, "未配置")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/0d819bdc-798c-431c-bcb2-342650626c76/control/enumValues/1", this.lang, "已配置")
                    }]
            }
        },
        {
            "id": "d9c8240c-ec01-461f-b22d-780748b052c1",
            "labelCode": "MomMaterialId.MomMaterialId_MomMark",
            "code": "MomMark",
            "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d9c8240c-ec01-461f-b22d-780748b052c1", this.lang, "牌号"),
            "placeHolder": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_QueryScheme/query-scheme-b4ra/d9c8240c-ec01-461f-b22d-780748b052c1/placeHolder", this.lang, ""),
            "control": {"id":"d9c8240c-ec01-461f-b22d-780748b052c1","controltype":"text","require":false}
        }]
                
                
}