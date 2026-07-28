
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
import { GCJMSYMQYGLRepository } from '../../models/gcjmsymqyglrepository';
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
import { submitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { cancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelrefresh1Handler } from '../../viewmodels/handlers/rootviewmodelrefresh1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodeldelete2Handler } from '../../viewmodels/handlers/rootviewmodeldelete2handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { GCJMSYMQYGLFormFrmControllerService as GCJMSYMQYGLFormFrmControllerService1 } from '../../services/gcjmsymqyglform_frm_controller';
import { GCJMSYMQYGLProxy } from '../../models/gcjmsymqyglproxy';
import { Modalcontainer1817gcjmsymqyglwhformRootComponent } from '../../externalcomponents/modalcontainer_1817/gcjmsymqyglwhform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_1817' : Modalcontainer1817gcjmsymqyglwhformRootComponent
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
        { provide: Repository, useExisting: GCJMSYMQYGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        GCJMSYMQYGLFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '2a2fb3db-9d34-4b96-8860-7129f4a40d1c' },
        GCJMSYMQYGLProxy,
        GCJMSYMQYGLRepository,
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
        { provide: FORM_ID, useValue: "d3b56e57-efc4-467b-8959-06b07072363b" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: submitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: cancelSubmitWithDataId1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelrefresh1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeldelete2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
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
        this.viewModel.Filter1(); 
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
        "id": "button-view",
        "text": this.langService.transform("button-view", this.lang, "查看"),
        "resourceId": "button-view",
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
        "id": "button-approve",
        "text": this.langService.transform("button-approve", this.lang, "提交审批"),
        "resourceId": "button-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel-approve",
        "text": this.langService.transform("button-cancel-approve", this.lang, "取消提交审批"),
        "resourceId": "button-cancel-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-u3o1",
        "text": this.langService.transform("toolBarItem-u3o1", this.lang, "删除"),
        "resourceId": "toolBarItem-u3o1",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'button-approve': !this.viewModel.stateMachine['canApprove'],
        'button-cancel-approve': !this.viewModel.stateMachine['canCancelApprove'],
        'toolBarItem-u3o1': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': false,
        'button-delete': false,
        'button-approve': false,
        'button-cancel-approve': false,
        'toolBarItem-u3o1': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodeldelete2(args);
                break;
            case 'button-approve': 
                this.viewModel.submitWithBizDefKey1(args);
                break;
            case 'button-cancel-approve': 
                this.viewModel.cancelSubmitWithDataId1(args);
                break;
            case 'toolBarItem-u3o1': 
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
    querySchemeContainer7dcq = {
        position: 'inHead',
        contents: [
        ]
    };
    Sectionqueryschemecontainer7dcqMainTitle = this.langService.transform("Section/query-scheme-container-7dcq/mainTitle", this.lang, "");
    Sectionqueryschemecontainer7dcqSubTitle = this.langService.transform("Section/query-scheme-container-7dcq/subTitle", this.lang, "");
    filterTextqueryscheme7dcq = this.langService.transform("QueryScheme/query-scheme-7dcq/filterText", this.lang, "");
    QuerySolutionqueryscheme7dcq = this.langService.transform("query-scheme-7dcq", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme7dcq = [
        {
            "id": "fdc94960-7b76-4afa-9782-01f5339e3ab0",
            "labelCode": "MomRegionCode",
            "code": "MomRegionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-7dcq/fdc94960-7b76-4afa-9782-01f5339e3ab0", this.lang, "区域编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-7dcq/fdc94960-7b76-4afa-9782-01f5339e3ab0/placeHolder", this.lang, ""),
            "control": {"id":"fdc94960-7b76-4afa-9782-01f5339e3ab0","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5cfce48d-cccf-43a6-be5c-d8a612bf517a",
            "labelCode": "MomAreaName",
            "code": "MomAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-7dcq/5cfce48d-cccf-43a6-be5c-d8a612bf517a", this.lang, "区域名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-7dcq/5cfce48d-cccf-43a6-be5c-d8a612bf517a/placeHolder", this.lang, ""),
            "control": {"id":"5cfce48d-cccf-43a6-be5c-d8a612bf517a","controltype":"text","require":false}
        },
        {
            "id": "6beb4038-b26f-4981-907e-e30afc99d3e2",
            "labelCode": "MomAssociatedPlant.MomAssociatedPlant_MomPlantName",
            "code": "MomPlantName",
            "name": this.langService.transform("QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2", this.lang, "所属厂区"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "GCJMSYMQYGL.momAssociatedPlant_MomAssociatedPlant_MomPlantName",
                "textField": "momPlantName",
                "valueField": "momPlantName",
                "idField": "id",
                "helpId": "5ba1cd73-8b92-44c1-9b8e-e483e365297f",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": false,
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                },
                "quickSelect": {
                    "enable": false,
                    "showMore": true,
                    "showItemsCount": 10
                }
            }
        }]
    presetFieldConfigsqueryscheme7dcq = [
        {
            "id": "fdc94960-7b76-4afa-9782-01f5339e3ab0",
            "labelCode": "MomRegionCode",
            "code": "MomRegionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-7dcq/fdc94960-7b76-4afa-9782-01f5339e3ab0", this.lang, "区域编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-7dcq/fdc94960-7b76-4afa-9782-01f5339e3ab0/placeHolder", this.lang, ""),
            "control": {"id":"fdc94960-7b76-4afa-9782-01f5339e3ab0","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "5cfce48d-cccf-43a6-be5c-d8a612bf517a",
            "labelCode": "MomAreaName",
            "code": "MomAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-7dcq/5cfce48d-cccf-43a6-be5c-d8a612bf517a", this.lang, "区域名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-7dcq/5cfce48d-cccf-43a6-be5c-d8a612bf517a/placeHolder", this.lang, ""),
            "control": {"id":"5cfce48d-cccf-43a6-be5c-d8a612bf517a","controltype":"text","require":false}
        },
        {
            "id": "6beb4038-b26f-4981-907e-e30afc99d3e2",
            "labelCode": "MomAssociatedPlant.MomAssociatedPlant_MomPlantName",
            "code": "MomPlantName",
            "name": this.langService.transform("QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2", this.lang, "所属厂区"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "GCJMSYMQYGL.momAssociatedPlant_MomAssociatedPlant_MomPlantName",
                "textField": "momPlantName",
                "valueField": "momPlantName",
                "idField": "id",
                "helpId": "5ba1cd73-8b92-44c1-9b8e-e483e365297f",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": false,
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                },
                "quickSelect": {
                    "enable": false,
                    "showMore": true,
                    "showItemsCount": 10
                }
            }
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'GCJMSYMQYGLForm-GCJMSYMQYGLWHForm-127505742',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}