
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
import { GCJMHQYJDGLRepository } from '../../models/gcjmhqyjdglrepository';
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
import { rootviewmodeldelete1Handler } from '../../viewmodels/handlers/rootviewmodeldelete1handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { GCJMHQYJDGLFrmControllerService as GCJMHQYJDGLFrmControllerService1 } from '../../services/gcjmhqyjdgl_frm_controller';
import { GCJMHQYJDGLProxy } from '../../models/gcjmhqyjdglproxy';
import { Modalcontainer2433gcjmhqyjdglcardformRootComponent } from '../../externalcomponents/modalcontainer_2433/gcjmhqyjdglcardform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_2433' : Modalcontainer2433gcjmhqyjdglcardformRootComponent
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
        { provide: Repository, useExisting: GCJMHQYJDGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        GCJMHQYJDGLFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '79aad722-27d2-488e-81a3-f16ff1545f19' },
        GCJMHQYJDGLProxy,
        GCJMHQYJDGLRepository,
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
        { provide: FORM_ID, useValue: "c39ae12c-e443-451d-8865-d7ea7756a3f0" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeldelete1Handler, multi: true },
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
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "删除"),
        "resourceId": "button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-avtv",
        "text": this.langService.transform("toolBarItem-avtv", this.lang, "删除"),
        "resourceId": "toolBarItem-avtv",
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
        'toolBarItem-avtv': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': false,
        'toolBarItem-avtv': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodeldelete1(args);
                break;
            case 'toolBarItem-avtv': 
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
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "e3481224-eebe-4445-99ae-3aea37ffb48f",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e3481224-eebe-4445-99ae-3aea37ffb48f", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e3481224-eebe-4445-99ae-3aea37ffb48f/placeHolder", this.lang, ""),
            "control": {"id":"e3481224-eebe-4445-99ae-3aea37ffb48f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "47bd0490-7a7e-4bd3-bfdd-6347435c41a2",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/47bd0490-7a7e-4bd3-bfdd-6347435c41a2", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/47bd0490-7a7e-4bd3-bfdd-6347435c41a2/placeHolder", this.lang, ""),
            "control": {"id":"47bd0490-7a7e-4bd3-bfdd-6347435c41a2","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "61a36607-5964-45a3-af24-41466f6b023e",
            "labelCode": "MomBaseCode",
            "code": "MomBaseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/61a36607-5964-45a3-af24-41466f6b023e", this.lang, "基地编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/61a36607-5964-45a3-af24-41466f6b023e/placeHolder", this.lang, ""),
            "control": {"id":"61a36607-5964-45a3-af24-41466f6b023e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8e4cbad6-493c-4d4e-86af-50ac5e4b1b83",
            "labelCode": "MomBaseName",
            "code": "MomBaseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8e4cbad6-493c-4d4e-86af-50ac5e4b1b83", this.lang, "基地名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8e4cbad6-493c-4d4e-86af-50ac5e4b1b83/placeHolder", this.lang, ""),
            "control": {"id":"8e4cbad6-493c-4d4e-86af-50ac5e4b1b83","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1043e673-c2ca-4a28-82f1-dee4e0b690e0",
            "labelCode": "MomBaseAddress",
            "code": "MomBaseAddress",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1043e673-c2ca-4a28-82f1-dee4e0b690e0", this.lang, "基地地址"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1043e673-c2ca-4a28-82f1-dee4e0b690e0/placeHolder", this.lang, ""),
            "control": {"id":"1043e673-c2ca-4a28-82f1-dee4e0b690e0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "18b13d53-e921-4c06-a005-570d7e0073e1",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/18b13d53-e921-4c06-a005-570d7e0073e1", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/18b13d53-e921-4c06-a005-570d7e0073e1/placeHolder", this.lang, ""),
            "control": {"id":"18b13d53-e921-4c06-a005-570d7e0073e1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "70af2dd5-dc79-4f05-b642-321da8c5b6e9",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/70af2dd5-dc79-4f05-b642-321da8c5b6e9", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/70af2dd5-dc79-4f05-b642-321da8c5b6e9/placeHolder", this.lang, ""),
            "control": {"id":"70af2dd5-dc79-4f05-b642-321da8c5b6e9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6cdb0e4d-9761-4d77-ae80-6217885c0bf9",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6cdb0e4d-9761-4d77-ae80-6217885c0bf9", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6cdb0e4d-9761-4d77-ae80-6217885c0bf9/placeHolder", this.lang, ""),
            "control": {"id":"6cdb0e4d-9761-4d77-ae80-6217885c0bf9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "498f3a92-3227-491a-b204-532fd417f9b9",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/498f3a92-3227-491a-b204-532fd417f9b9", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/498f3a92-3227-491a-b204-532fd417f9b9/placeHolder", this.lang, ""),
            "control": {"id":"498f3a92-3227-491a-b204-532fd417f9b9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bb9fc752-fb81-4b11-87f2-b8ed53214f97",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb9fc752-fb81-4b11-87f2-b8ed53214f97", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb9fc752-fb81-4b11-87f2-b8ed53214f97/placeHolder", this.lang, ""),
            "control": {"id":"bb9fc752-fb81-4b11-87f2-b8ed53214f97","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5a1a7e1f-c029-4eda-bd3d-d14d216c2e17",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5a1a7e1f-c029-4eda-bd3d-d14d216c2e17", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5a1a7e1f-c029-4eda-bd3d-d14d216c2e17/placeHolder", this.lang, ""),
            "control": {"id":"5a1a7e1f-c029-4eda-bd3d-d14d216c2e17","controltype":"text","require":false,"className":""}
        },
        {
            "id": "68b274e7-8f58-4b3e-80a9-58356fad933a",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/68b274e7-8f58-4b3e-80a9-58356fad933a", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/68b274e7-8f58-4b3e-80a9-58356fad933a/placeHolder", this.lang, ""),
            "control": {"id":"68b274e7-8f58-4b3e-80a9-58356fad933a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "60d541e6-9228-4a28-a9ca-4a5f70f9498b",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/60d541e6-9228-4a28-a9ca-4a5f70f9498b", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/60d541e6-9228-4a28-a9ca-4a5f70f9498b/placeHolder", this.lang, ""),
            "control": {"id":"60d541e6-9228-4a28-a9ca-4a5f70f9498b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f29c968d-bb29-4fb8-a4bb-1d65aea90bc9",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f29c968d-bb29-4fb8-a4bb-1d65aea90bc9", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f29c968d-bb29-4fb8-a4bb-1d65aea90bc9/placeHolder", this.lang, ""),
            "control": {"id":"f29c968d-bb29-4fb8-a4bb-1d65aea90bc9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d8733f5c-648a-406e-bb7f-478779b381fb",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d8733f5c-648a-406e-bb7f-478779b381fb", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d8733f5c-648a-406e-bb7f-478779b381fb/placeHolder", this.lang, ""),
            "control": {"id":"d8733f5c-648a-406e-bb7f-478779b381fb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a1aa2a1c-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"a1aa2a1c-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a1aa2a1c-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"a1aa2a1c-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "a1aa2a1c-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"a1aa2a1c-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a1aa2a1c-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a1aa2a1c-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"a1aa2a1c-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "f930569e-8521-492e-954d-25cc09cf98fc",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc/control/enumValues/0", this.lang, "是")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc/control/enumValues/1", this.lang, "否")
                    }]
            }
        },
        {
            "id": "36c6f57f-2bed-42c3-9382-8bc58bc4b13a",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/36c6f57f-2bed-42c3-9382-8bc58bc4b13a", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/36c6f57f-2bed-42c3-9382-8bc58bc4b13a/placeHolder", this.lang, ""),
            "control": {"id":"36c6f57f-2bed-42c3-9382-8bc58bc4b13a","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "61a36607-5964-45a3-af24-41466f6b023e",
            "labelCode": "MomBaseCode",
            "code": "MomBaseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/61a36607-5964-45a3-af24-41466f6b023e", this.lang, "基地编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/61a36607-5964-45a3-af24-41466f6b023e/placeHolder", this.lang, ""),
            "control": {"id":"61a36607-5964-45a3-af24-41466f6b023e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8e4cbad6-493c-4d4e-86af-50ac5e4b1b83",
            "labelCode": "MomBaseName",
            "code": "MomBaseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8e4cbad6-493c-4d4e-86af-50ac5e4b1b83", this.lang, "基地名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8e4cbad6-493c-4d4e-86af-50ac5e4b1b83/placeHolder", this.lang, ""),
            "control": {"id":"8e4cbad6-493c-4d4e-86af-50ac5e4b1b83","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'GCJMHQYJDGL-GCJMHQYJDGLCardForm-6500418472',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}