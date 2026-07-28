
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

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { AppContext, FORM_ID,  PARAM_TYPE_TRANSFORM_TOKEN } from '@farris/devkit';
import { BE_SESSION_HANDLING_STRATEGY_TOKEN } from '@farris/bef';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { RootViewmodel } from '../../viewmodels/rootviewmodel';
import { DGMOMGLHQYMJGLRepository } from '../../models/dgmomglhqymjglrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Save1Handler } from '../../viewmodels/handlers/save1handler';
import { Cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { DGMOMGLHQYMJGLProxy } from '../../models/dgmomglhqymjglproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYMJGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '83d04718-0426-49c1-b283-6455a1e46dda' },
        DGMOMGLHQYMJGLProxy,
        DGMOMGLHQYMJGLRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
        { provide: WEBAPI_PREFIX_TOKEN, useFactory: resolveBasePath, deps:[ GSPFrameworkCommonService ] },
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
        FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "602c33c1-8be7-47ab-88b1-abeaea7d98ad" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: RootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
        "text": this.langService.transform("button-add", this.lang, "新增"),
        "resourceId": "button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("button-edit", this.lang, "编辑"),
        "resourceId": "button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("button-save", this.lang, "保存"),
        "resourceId": "button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("button-cancel", this.lang, "取消"),
        "resourceId": "button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "删除"),
        "resourceId": "button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-1tdw",
        "text": this.langService.transform("toolBarItem-1tdw", this.lang, "批量编辑"),
        "resourceId": "toolBarItem-1tdw",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'toolBarItem-1tdw': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'button-delete': true,
        'toolBarItem-1tdw': true,
    };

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
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
            case 'toolBarItem-1tdw': 
                this.viewModel.dataGridComponentViewmodel.rootviewmodelopenBatchEditDialog1(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    querySchemeContainer9x71 = {
        position: 'inHead',
        contents: [
        ]
    };
    Sectionqueryschemecontainer9x71MainTitle = this.langService.transform("Section/query-scheme-container-9x71/mainTitle", this.lang, "");
    Sectionqueryschemecontainer9x71SubTitle = this.langService.transform("Section/query-scheme-container-9x71/subTitle", this.lang, "");
    filterTextqueryscheme9x71 = this.langService.transform("QueryScheme/query-scheme-9x71/filterText", this.lang, "");
    QuerySolutionqueryscheme9x71 = this.langService.transform("query-scheme-9x71", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme9x71 = [
        {
            "id": "8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb",
            "labelCode": "MomTemplateName",
            "code": "MomTemplateName",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb/placeHolder", this.lang, ""),
            "control": {"id":"8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "7683fc3d-f8d9-4053-bc5c-820b6ab850fb",
            "labelCode": "MomDrawingNumber",
            "code": "MomDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/7683fc3d-f8d9-4053-bc5c-820b6ab850fb", this.lang, "图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/7683fc3d-f8d9-4053-bc5c-820b6ab850fb/placeHolder", this.lang, ""),
            "control": {"id":"7683fc3d-f8d9-4053-bc5c-820b6ab850fb","controltype":"text","require":false}
        },
        {
            "id": "faddfbd6-aa6a-47c8-9daf-aef37d899573",
            "labelCode": "MomDateInclusion",
            "code": "MomDateInclusion",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/faddfbd6-aa6a-47c8-9daf-aef37d899573", this.lang, "收录日期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/faddfbd6-aa6a-47c8-9daf-aef37d899573/placeHolder", this.lang, ""),
            "control": {"id":"faddfbd6-aa6a-47c8-9daf-aef37d899573","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDateInclusion","endFieldCode":"MomDateInclusion"}
        },
        {
            "id": "250c8845-ee75-4424-8e30-bbea15ceea85",
            "labelCode": "MomCombinedEquipment",
            "code": "MomCombinedEquipment",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85", this.lang, "联用设备"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/control/enumValues/0", this.lang, "长管一线")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/control/enumValues/1", this.lang, "长管二线")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme9x71 = [
        {
            "id": "8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb",
            "labelCode": "MomTemplateName",
            "code": "MomTemplateName",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb/placeHolder", this.lang, ""),
            "control": {"id":"8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "7683fc3d-f8d9-4053-bc5c-820b6ab850fb",
            "labelCode": "MomDrawingNumber",
            "code": "MomDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/7683fc3d-f8d9-4053-bc5c-820b6ab850fb", this.lang, "图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/7683fc3d-f8d9-4053-bc5c-820b6ab850fb/placeHolder", this.lang, ""),
            "control": {"id":"7683fc3d-f8d9-4053-bc5c-820b6ab850fb","controltype":"text","require":false}
        },
        {
            "id": "faddfbd6-aa6a-47c8-9daf-aef37d899573",
            "labelCode": "MomDateInclusion",
            "code": "MomDateInclusion",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/faddfbd6-aa6a-47c8-9daf-aef37d899573", this.lang, "收录日期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/faddfbd6-aa6a-47c8-9daf-aef37d899573/placeHolder", this.lang, ""),
            "control": {"id":"faddfbd6-aa6a-47c8-9daf-aef37d899573","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDateInclusion","endFieldCode":"MomDateInclusion"}
        },
        {
            "id": "250c8845-ee75-4424-8e30-bbea15ceea85",
            "labelCode": "MomCombinedEquipment",
            "code": "MomCombinedEquipment",
            "name": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85", this.lang, "联用设备"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/control/enumValues/0", this.lang, "长管一线")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/control/enumValues/1", this.lang, "长管二线")
                    }]
            }
        }]
                
                
}