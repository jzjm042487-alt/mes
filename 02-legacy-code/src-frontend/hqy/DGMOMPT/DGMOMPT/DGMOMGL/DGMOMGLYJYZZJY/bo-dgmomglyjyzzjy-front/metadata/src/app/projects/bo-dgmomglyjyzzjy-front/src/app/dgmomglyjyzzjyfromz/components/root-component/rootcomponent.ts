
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

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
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
import { DGMOMGLYJYZZJYRepository } from '../../models/dgmomglyjyzzjyrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Search1Handler } from '../../viewmodels/handlers/search1handler';
import { RemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { View1Handler } from '../../viewmodels/handlers/view1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Filter1Handler } from '../../viewmodels/handlers/filter1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { rootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { DGMOMGLYJYZZJYFromZFrmControllerService as DGMOMGLYJYZZJYFromZFrmControllerService1 } from '../../services/dgmomglyjyzzjyfromz_frm_controller';
import { DGMOMGLYJYZZJYProxy } from '../../models/dgmomglyjyzzjyproxy';
import { Modalcontainer3371dgmomglyjyzzjyfromtRootComponent } from '../../externalcomponents/modalcontainer_3371/dgmomglyjyzzjyfromt/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_3371' : Modalcontainer3371dgmomglyjyzzjyfromtRootComponent
}

declare var System: any;
@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLYJYZZJYRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLYJYZZJYFromZFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '370b3c7b-ebe4-4c06-845b-6be1bb37f532' },
        DGMOMGLYJYZZJYProxy,
        DGMOMGLYJYZZJYRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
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
        { provide: FORM_ID, useValue: "ca370fb2-6489-425d-beb1-191a09d20ce9" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Search1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: View1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Filter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelLoad1Handler, multi: true },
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
        this.viewModel.dataGridComponentViewmodel.datagridcomponentviewmodelFilter1(); 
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
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "删除"),
        "resourceId": "button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelselectOpenTk1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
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
    querySchemeContainerPjti = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemecontainerpjtiMainTitle = this.langService.transform("Section/query-scheme-container-pjti/mainTitle", this.lang, "");
    SectionqueryschemecontainerpjtiSubTitle = this.langService.transform("Section/query-scheme-container-pjti/subTitle", this.lang, "");
    QuerySolutionqueryschemepjti = this.langService.transform("query-scheme-pjti", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemepjti = [
        {
            "id": "1dd33e2e-a539-4f4d-9774-5e2add3bf171",
            "labelCode": "MomLevelSort",
            "code": "MomLevelSort",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171", this.lang, "标准分类"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/0", this.lang, "制造标准")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/1", this.lang, "检验标准")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/2", this.lang, "制造/检验标准")
                    }]
            }
        },
        {
            "id": "b497a20b-84eb-46de-bfea-69ccf4bad09c",
            "labelCode": "MomLLevelCode",
            "code": "MomLLevelCode",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/b497a20b-84eb-46de-bfea-69ccf4bad09c", this.lang, "标准编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/b497a20b-84eb-46de-bfea-69ccf4bad09c/placeHolder", this.lang, ""),
            "control": {"id":"b497a20b-84eb-46de-bfea-69ccf4bad09c","controltype":"text","require":false}
        },
        {
            "id": "ba711b38-ffe4-4df9-8cc8-088ea08e2fc9",
            "labelCode": "MomLevelName",
            "code": "MomLevelName",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9", this.lang, "标准名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9/placeHolder", this.lang, ""),
            "control": {"id":"ba711b38-ffe4-4df9-8cc8-088ea08e2fc9","controltype":"text","require":false}
        },
        {
            "id": "33b60e28-8fc5-4da2-9e58-131ba4d6e30c",
            "labelCode": "MomLevelType",
            "code": "MomLevelType",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c", this.lang, "标准类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/0", this.lang, "法规")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/1", this.lang, "行业标准")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/2", this.lang, "公司标准")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/3", this.lang, "国标")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/4", this.lang, "欧标")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/5", this.lang, "阿斯米")
                    },
                    {
                        "value": "6",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/6", this.lang, "民用核电 ")
                    },
                    {
                        "value": "7",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/7", this.lang, "硬度壁厚")
                    }]
            }
        }]
    presetFieldConfigsqueryschemepjti = [
        {
            "id": "1dd33e2e-a539-4f4d-9774-5e2add3bf171",
            "labelCode": "MomLevelSort",
            "code": "MomLevelSort",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171", this.lang, "标准分类"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/0", this.lang, "制造标准")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/1", this.lang, "检验标准")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/1dd33e2e-a539-4f4d-9774-5e2add3bf171/control/enumValues/2", this.lang, "制造/检验标准")
                    }]
            }
        },
        {
            "id": "b497a20b-84eb-46de-bfea-69ccf4bad09c",
            "labelCode": "MomLLevelCode",
            "code": "MomLLevelCode",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/b497a20b-84eb-46de-bfea-69ccf4bad09c", this.lang, "标准编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/b497a20b-84eb-46de-bfea-69ccf4bad09c/placeHolder", this.lang, ""),
            "control": {"id":"b497a20b-84eb-46de-bfea-69ccf4bad09c","controltype":"text","require":false}
        },
        {
            "id": "ba711b38-ffe4-4df9-8cc8-088ea08e2fc9",
            "labelCode": "MomLevelName",
            "code": "MomLevelName",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9", this.lang, "标准名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/ba711b38-ffe4-4df9-8cc8-088ea08e2fc9/placeHolder", this.lang, ""),
            "control": {"id":"ba711b38-ffe4-4df9-8cc8-088ea08e2fc9","controltype":"text","require":false}
        },
        {
            "id": "33b60e28-8fc5-4da2-9e58-131ba4d6e30c",
            "labelCode": "MomLevelType",
            "code": "MomLevelType",
            "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c", this.lang, "标准类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/0", this.lang, "法规")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/1", this.lang, "行业标准")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/2", this.lang, "公司标准")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/3", this.lang, "国标")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/4", this.lang, "欧标")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/5", this.lang, "阿斯米")
                    },
                    {
                        "value": "6",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/6", this.lang, "民用核电 ")
                    },
                    {
                        "value": "7",
                        "name": this.langService.transform("QueryScheme/query-scheme-pjti/33b60e28-8fc5-4da2-9e58-131ba4d6e30c/control/enumValues/7", this.lang, "硬度壁厚")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: '保存',
        token: 'DGMOMGLYJYZZJYFromZ-DGMOMGLYJYZZJYFromT-579381984',
    })
    public 保存(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}