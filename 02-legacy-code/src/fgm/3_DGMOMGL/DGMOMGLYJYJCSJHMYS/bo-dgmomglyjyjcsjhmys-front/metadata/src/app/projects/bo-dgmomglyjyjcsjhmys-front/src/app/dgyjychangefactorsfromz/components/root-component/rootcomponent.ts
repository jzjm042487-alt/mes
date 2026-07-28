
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
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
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
import { DgYjyChangeFactorsRepository } from '../../models/dgyjychangefactorsrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { method1Handler } from '../../viewmodels/handlers/method1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { DgYjyChangeFactorsFromZFrmControllerService as DgYjyChangeFactorsFromZFrmControllerService1 } from '../../services/dgyjychangefactorsfromz_frm_controller';
import { DgYjyChangeFactorsProxy } from '../../models/dgyjychangefactorsproxy';
import { Modalcontainer4310dgyjychangefactorsfromtRootComponent } from '../../externalcomponents/modalcontainer_4310/dgyjychangefactorsfromt/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_4310' : Modalcontainer4310dgyjychangefactorsfromtRootComponent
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
        { provide: Repository, useExisting: DgYjyChangeFactorsRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DgYjyChangeFactorsFromZFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DgYjyChangeFactorsProxy,
        DgYjyChangeFactorsRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "57f0a06c-f0c5-4e92-8bff-ad4f85155638" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: method1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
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
                    'showType': 'all'
                });
            } else {
                this.verifyService.clear();
            }
        });
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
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
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    }
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "8fd6f5c3-28d0-4456-a00d-c7eb07db1f23",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8fd6f5c3-28d0-4456-a00d-c7eb07db1f23", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8fd6f5c3-28d0-4456-a00d-c7eb07db1f23/placeHolder", this.lang, ""),
            "control": {"id":"8fd6f5c3-28d0-4456-a00d-c7eb07db1f23","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "86b46c92-9264-4bfb-9bc2-cae1c3a22747",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/86b46c92-9264-4bfb-9bc2-cae1c3a22747", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/86b46c92-9264-4bfb-9bc2-cae1c3a22747/placeHolder", this.lang, ""),
            "control": {"id":"86b46c92-9264-4bfb-9bc2-cae1c3a22747","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "fb915bd4-2942-4160-9df8-9d67b031041c",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fb915bd4-2942-4160-9df8-9d67b031041c", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fb915bd4-2942-4160-9df8-9d67b031041c/placeHolder", this.lang, ""),
            "control": {"id":"fb915bd4-2942-4160-9df8-9d67b031041c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6a708f0e-6c1a-4071-b300-79f5958589ec",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6a708f0e-6c1a-4071-b300-79f5958589ec", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6a708f0e-6c1a-4071-b300-79f5958589ec/placeHolder", this.lang, ""),
            "control": {"id":"6a708f0e-6c1a-4071-b300-79f5958589ec","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2471dae3-a426-42b8-bf5f-4591a3bd08c1",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2471dae3-a426-42b8-bf5f-4591a3bd08c1", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2471dae3-a426-42b8-bf5f-4591a3bd08c1/placeHolder", this.lang, ""),
            "control": {"id":"2471dae3-a426-42b8-bf5f-4591a3bd08c1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "62b4c6df-9a72-4562-b6ed-6aa6f77f7943",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/62b4c6df-9a72-4562-b6ed-6aa6f77f7943", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/62b4c6df-9a72-4562-b6ed-6aa6f77f7943/placeHolder", this.lang, ""),
            "control": {"id":"62b4c6df-9a72-4562-b6ed-6aa6f77f7943","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ec7fa7f4-7c5d-470c-87a8-d2b6ca992663",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ec7fa7f4-7c5d-470c-87a8-d2b6ca992663", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ec7fa7f4-7c5d-470c-87a8-d2b6ca992663/placeHolder", this.lang, ""),
            "control": {"id":"ec7fa7f4-7c5d-470c-87a8-d2b6ca992663","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a7a10aac-2ce3-4b75-a152-75d82f9f0399",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a7a10aac-2ce3-4b75-a152-75d82f9f0399", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a7a10aac-2ce3-4b75-a152-75d82f9f0399/placeHolder", this.lang, ""),
            "control": {"id":"a7a10aac-2ce3-4b75-a152-75d82f9f0399","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9fd62c88-9e6e-4512-9bbc-79dfb435da6e",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9fd62c88-9e6e-4512-9bbc-79dfb435da6e", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9fd62c88-9e6e-4512-9bbc-79dfb435da6e/placeHolder", this.lang, ""),
            "control": {"id":"9fd62c88-9e6e-4512-9bbc-79dfb435da6e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9093b8bf-0de1-4d3d-80c5-6690941d0bfe",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9093b8bf-0de1-4d3d-80c5-6690941d0bfe", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9093b8bf-0de1-4d3d-80c5-6690941d0bfe/placeHolder", this.lang, ""),
            "control": {"id":"9093b8bf-0de1-4d3d-80c5-6690941d0bfe","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb/placeHolder", this.lang, ""),
            "control": {"id":"ca12b912-b1c8-4ddd-b4ed-d0aae3ef85fb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4/placeHolder", this.lang, ""),
            "control": {"id":"dbd2c8c4-d3fc-46fa-a1db-1b4c1fe89fe4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4be9e370-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"4be9e370-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4be9e370-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"4be9e370-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "4be9e370-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"4be9e370-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4be9e370-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4be9e370-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"4be9e370-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1ad9b52b-ce52-40dd-af91-b5a8f37d9b6e/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "224fe727-ab19-4106-b7ed-0e4f3ff22d14",
            "labelCode": "MomFactoryName.MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/224fe727-ab19-4106-b7ed-0e4f3ff22d14", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/224fe727-ab19-4106-b7ed-0e4f3ff22d14/placeHolder", this.lang, ""),
            "control": {"id":"224fe727-ab19-4106-b7ed-0e4f3ff22d14","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "c6c1da04-9330-4dbf-a968-acfa17bee490",
            "labelCode": "MomFactoryName.MomFactoryName_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c6c1da04-9330-4dbf-a968-acfa17bee490", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c6c1da04-9330-4dbf-a968-acfa17bee490/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjyChangeFactors.momFactoryName_MomFactoryName_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'},
                "singleSelect": false,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "2a59c843-bfe7-4ca7-b7c9-b0ce77138175",
            "labelCode": "MomWorkCenterName.MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2a59c843-bfe7-4ca7-b7c9-b0ce77138175", this.lang, "所属工作中心"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2a59c843-bfe7-4ca7-b7c9-b0ce77138175/placeHolder", this.lang, ""),
            "control": {"id":"2a59c843-bfe7-4ca7-b7c9-b0ce77138175","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "112ce25c-7811-4ca7-b8da-3a854f97862b",
            "labelCode": "MomWorkCenterName.MomWorkCenterName_MomWorkCenterName",
            "code": "MomWorkCenterName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/112ce25c-7811-4ca7-b8da-3a854f97862b", this.lang, "工作中心名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/112ce25c-7811-4ca7-b8da-3a854f97862b/placeHolder", this.lang, ""),
            "control": {"id":"112ce25c-7811-4ca7-b8da-3a854f97862b","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
            "labelCode": "MomChangeFactors",
            "code": "MomChangeFactors",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353", this.lang, "换模因素"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/0", this.lang, "管子外径变化")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/1", this.lang, "管子壁厚变换 ")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/2", this.lang, "弯管半径变化")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/3", this.lang, "管子规格变化")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "c6c1da04-9330-4dbf-a968-acfa17bee490",
            "labelCode": "MomFactoryName.MomFactoryName_MomFactoryName",
            "code": "MomFactoryName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c6c1da04-9330-4dbf-a968-acfa17bee490", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c6c1da04-9330-4dbf-a968-acfa17bee490/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjyChangeFactors.momFactoryName_MomFactoryName_MomFactoryName",
                "textField": "momFactoryName",
                "valueField": "momFactoryName",
                "idField": "id",
                "helpId": "096444df-aefb-4611-adb6-e1e01138d287",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momFactoryName.momFactoryName','momFactoryName':'momFactoryName.momFactoryName_MomFactoryName'},
                "singleSelect": false,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "bb05aa48-78e9-42e5-99e4-3bf8746fd353",
            "labelCode": "MomChangeFactors",
            "code": "MomChangeFactors",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353", this.lang, "换模因素"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/0", this.lang, "管子外径变化")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/1", this.lang, "管子壁厚变换 ")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/2", this.lang, "弯管半径变化")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/bb05aa48-78e9-42e5-99e4-3bf8746fd353/control/enumValues/3", this.lang, "管子规格变化")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'DgYjyChangeFactorsFromZ-DgYjyChangeFactorsFromT-3182237795',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}