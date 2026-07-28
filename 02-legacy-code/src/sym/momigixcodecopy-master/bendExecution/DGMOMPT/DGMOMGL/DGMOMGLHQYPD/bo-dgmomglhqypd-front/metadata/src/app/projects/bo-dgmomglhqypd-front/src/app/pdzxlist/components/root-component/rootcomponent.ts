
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
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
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
import { DGMOMGLSYMPDRepository } from '../../models/dgmomglsympdrepository';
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
import { DGMOMGLSYMPDProxy } from '../../models/dgmomglsympdproxy';
import { Modalcontainer9279pdzxmxwhRootComponent } from '../../externalcomponents/modalcontainer_9279/pdzxmxwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_9279' : Modalcontainer9279pdzxmxwhRootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMPDRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        DGMOMGLSYMPDProxy,
        DGMOMGLSYMPDRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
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
        { provide: FORM_ID, useValue: "bb2b90d3-a084-4ede-877a-1809f910072c" },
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
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-view': !this.viewModel.stateMachine['canView'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': false,
            'button-edit': false,
            'button-view': false,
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
            case 'button-view': 
                this.viewModel.View1(args);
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
            "id": "6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a/placeHolder", this.lang, ""),
            "control": {"id":"6a7a8b67-6d7a-4c4b-aa77-b1c408f4d91a","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "bca1a93a-4615-4424-88c8-8bc9bcf386ea",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bca1a93a-4615-4424-88c8-8bc9bcf386ea", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bca1a93a-4615-4424-88c8-8bc9bcf386ea/placeHolder", this.lang, ""),
            "control": {"id":"bca1a93a-4615-4424-88c8-8bc9bcf386ea","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "50162d97-e836-44c0-935a-62560fb2beff",
            "labelCode": "MomTaskCode",
            "code": "MomTaskCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/50162d97-e836-44c0-935a-62560fb2beff", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/50162d97-e836-44c0-935a-62560fb2beff/placeHolder", this.lang, ""),
            "control": {"id":"50162d97-e836-44c0-935a-62560fb2beff","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fd34ae99-6fa2-4891-8111-4e4511852644",
            "labelCode": "MomWareHouseId.MomWareHouseId",
            "code": "MomWareHouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fd34ae99-6fa2-4891-8111-4e4511852644", this.lang, "盘点仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fd34ae99-6fa2-4891-8111-4e4511852644/placeHolder", this.lang, ""),
            "control": {"id":"fd34ae99-6fa2-4891-8111-4e4511852644","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6d3c8d4f-9c95-4719-b602-4d738e9bcfc0",
            "labelCode": "MomWareHouseId.MomWareHouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6d3c8d4f-9c95-4719-b602-4d738e9bcfc0", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6d3c8d4f-9c95-4719-b602-4d738e9bcfc0/placeHolder", this.lang, ""),
            "control": {"id":"6d3c8d4f-9c95-4719-b602-4d738e9bcfc0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "caba66a1-ec68-4b00-94aa-f2466550815a",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/caba66a1-ec68-4b00-94aa-f2466550815a", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/caba66a1-ec68-4b00-94aa-f2466550815a/placeHolder", this.lang, ""),
            "control": {
                "controltype": "help",
                "require": false,
                "uri": "DGMOMGLSYMPD.momWareHouseId_MomWareHouseId_MomWarehouseName",
                "textField": "momWarehouseName",
                "valueField": "id",
                "idField": "id",
                "helpId": "4a786305-4f06-4aa5-a02a-ec5306445d33",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "dialogTitle": this.langService.transform("QueryScheme/query-scheme-1/caba66a1-ec68-4b00-94aa-f2466550815a/control/help/dialogTitle", this.lang, ""),
                "singleSelect": true,
                "enableCascade": false,
                "cascadeStatus": "enable",
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "nosearch": true,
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
        },
        {
            "id": "262dd618-4c9c-4962-b42b-02777e0f3f1a",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/262dd618-4c9c-4962-b42b-02777e0f3f1a", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/262dd618-4c9c-4962-b42b-02777e0f3f1a/placeHolder", this.lang, ""),
            "control": {"id":"262dd618-4c9c-4962-b42b-02777e0f3f1a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6ba060b6-9ebd-4e01-9d26-442cb1edefc0",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6ba060b6-9ebd-4e01-9d26-442cb1edefc0", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6ba060b6-9ebd-4e01-9d26-442cb1edefc0/placeHolder", this.lang, ""),
            "control": {"id":"6ba060b6-9ebd-4e01-9d26-442cb1edefc0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3ec14076-302d-4b23-b587-6fc45dd3eed2",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3ec14076-302d-4b23-b587-6fc45dd3eed2", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3ec14076-302d-4b23-b587-6fc45dd3eed2/placeHolder", this.lang, ""),
            "control": {"id":"3ec14076-302d-4b23-b587-6fc45dd3eed2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "768175f7-a3f4-41a0-83c0-bf8086d85fd4",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseHead_ID",
            "code": "ID(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/768175f7-a3f4-41a0-83c0-bf8086d85fd4", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/768175f7-a3f4-41a0-83c0-bf8086d85fd4/placeHolder", this.lang, ""),
            "control": {"id":"768175f7-a3f4-41a0-83c0-bf8086d85fd4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "79a1416a-766b-4685-852e-4aa604ca28c9",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomWarehouseHead_Name",
            "code": "Name(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/79a1416a-766b-4685-852e-4aa604ca28c9", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/79a1416a-766b-4685-852e-4aa604ca28c9/placeHolder", this.lang, ""),
            "control": {"id":"79a1416a-766b-4685-852e-4aa604ca28c9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f25e25e1-34b0-4686-8793-f3c0935d7e0f",
            "labelCode": "MomWareHouseId.MomWareHouseId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f25e25e1-34b0-4686-8793-f3c0935d7e0f", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f25e25e1-34b0-4686-8793-f3c0935d7e0f/placeHolder", this.lang, ""),
            "control": {"id":"f25e25e1-34b0-4686-8793-f3c0935d7e0f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5a090338-0fd1-47bc-bad1-7c31feebe052",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_ID",
            "code": "ID(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5a090338-0fd1-47bc-bad1-7c31feebe052", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5a090338-0fd1-47bc-bad1-7c31feebe052/placeHolder", this.lang, ""),
            "control": {"id":"5a090338-0fd1-47bc-bad1-7c31feebe052","controltype":"text","require":false,"className":""}
        },
        {
            "id": "040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e",
            "labelCode": "MomWareHouseId.MomWareHouseId_MomAffiliatedFactory_MomFactoryName",
            "code": "MomFactoryName(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e/placeHolder", this.lang, ""),
            "control": {"id":"040ff8eb-34bb-4ad4-a9b2-5d85a7275f0e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "119acb36-80be-4e57-a13c-45521a3cec4f",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId",
            "code": "MomInventoryDetailsId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/119acb36-80be-4e57-a13c-45521a3cec4f", this.lang, "库存明细id（已弃用）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/119acb36-80be-4e57-a13c-45521a3cec4f/placeHolder", this.lang, ""),
            "control": {"id":"119acb36-80be-4e57-a13c-45521a3cec4f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0bd37338-8493-4f55-a9f3-72edf7b3c82c",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0bd37338-8493-4f55-a9f3-72edf7b3c82c", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0bd37338-8493-4f55-a9f3-72edf7b3c82c/placeHolder", this.lang, ""),
            "control": {"id":"0bd37338-8493-4f55-a9f3-72edf7b3c82c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a88872ba-ba86-41a8-9001-63f483fdde83",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomlnOrOutBoundId",
            "code": "MomlnOrOutBoundId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a88872ba-ba86-41a8-9001-63f483fdde83", this.lang, "出入库明细id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a88872ba-ba86-41a8-9001-63f483fdde83/placeHolder", this.lang, ""),
            "control": {"id":"a88872ba-ba86-41a8-9001-63f483fdde83","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a88718a8-1f51-4888-b758-8328bed880d2",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock",
            "code": "MomAvailableStock",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a88718a8-1f51-4888-b758-8328bed880d2", this.lang, "可用库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a88718a8-1f51-4888-b758-8328bed880d2/placeHolder", this.lang, ""),
            "control": {"id":"a88718a8-1f51-4888-b758-8328bed880d2","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "bb909344-2a0c-413e-b837-c7bd407b06d6",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity",
            "code": "MomOutBoundQuantity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb909344-2a0c-413e-b837-c7bd407b06d6", this.lang, "待出库数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb909344-2a0c-413e-b837-c7bd407b06d6/placeHolder", this.lang, ""),
            "control": {"id":"bb909344-2a0c-413e-b837-c7bd407b06d6","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "a4565fdf-6768-4a9a-a26f-10ef728dff51",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory",
            "code": "MomPhysicallnventory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a4565fdf-6768-4a9a-a26f-10ef728dff51", this.lang, "实物库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a4565fdf-6768-4a9a-a26f-10ef728dff51/placeHolder", this.lang, ""),
            "control": {"id":"a4565fdf-6768-4a9a-a26f-10ef728dff51","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "37495035-428f-4c5d-8ad5-f47d114b8968",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity",
            "code": "MomCollectibleQuantity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/37495035-428f-4c5d-8ad5-f47d114b8968", this.lang, "可领用库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/37495035-428f-4c5d-8ad5-f47d114b8968/placeHolder", this.lang, ""),
            "control": {"id":"37495035-428f-4c5d-8ad5-f47d114b8968","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "f913984f-e5d6-402f-9890-7354e188aa1b",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f913984f-e5d6-402f-9890-7354e188aa1b", this.lang, "仓库id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f913984f-e5d6-402f-9890-7354e188aa1b/placeHolder", this.lang, ""),
            "control": {"id":"f913984f-e5d6-402f-9890-7354e188aa1b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2373d832-0eec-466a-a46a-bd95193a64be",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId",
            "code": "MomReservoirAreaId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2373d832-0eec-466a-a46a-bd95193a64be", this.lang, "库区id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2373d832-0eec-466a-a46a-bd95193a64be/placeHolder", this.lang, ""),
            "control": {"id":"2373d832-0eec-466a-a46a-bd95193a64be","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b3a6cf49-2fa9-4a45-b35c-243cb825525a",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId",
            "code": "MomMaterialId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b3a6cf49-2fa9-4a45-b35c-243cb825525a", this.lang, "物料信息id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b3a6cf49-2fa9-4a45-b35c-243cb825525a/placeHolder", this.lang, ""),
            "control": {"id":"b3a6cf49-2fa9-4a45-b35c-243cb825525a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a039625f-4d7e-4487-9efe-13ff5d506215",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId",
            "code": "MomGoodsAllocationId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a039625f-4d7e-4487-9efe-13ff5d506215", this.lang, "货位id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a039625f-4d7e-4487-9efe-13ff5d506215/placeHolder", this.lang, ""),
            "control": {"id":"a039625f-4d7e-4487-9efe-13ff5d506215","controltype":"text","require":false,"className":""}
        },
        {
            "id": "65303cdb-03c5-4240-aede-d5baf21ebdeb",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime",
            "code": "MomStartBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/65303cdb-03c5-4240-aede-d5baf21ebdeb", this.lang, "开始烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/65303cdb-03c5-4240-aede-d5baf21ebdeb/placeHolder", this.lang, ""),
            "control": {"id":"65303cdb-03c5-4240-aede-d5baf21ebdeb","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomStartBakingTime","endFieldCode":"MomStartBakingTime"}
        },
        {
            "id": "1f92dcb1-4516-4038-90bb-964a921c5cf9",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime",
            "code": "MomEndBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1f92dcb1-4516-4038-90bb-964a921c5cf9", this.lang, "完成烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1f92dcb1-4516-4038-90bb-964a921c5cf9/placeHolder", this.lang, ""),
            "control": {"id":"1f92dcb1-4516-4038-90bb-964a921c5cf9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomEndBakingTime","endFieldCode":"MomEndBakingTime"}
        },
        {
            "id": "0989a6c6-5b60-466f-b9ba-fff5520a1fad",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName",
            "code": "MomWarehouseName(MomWarehouseId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0989a6c6-5b60-466f-b9ba-fff5520a1fad", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0989a6c6-5b60-466f-b9ba-fff5520a1fad/placeHolder", this.lang, ""),
            "control": {"id":"0989a6c6-5b60-466f-b9ba-fff5520a1fad","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f339ff2b-0c87-4971-b1b9-e5796c4ab5bc",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode",
            "code": "MomWarehouseCode(MomWarehouseId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f339ff2b-0c87-4971-b1b9-e5796c4ab5bc", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f339ff2b-0c87-4971-b1b9-e5796c4ab5bc/placeHolder", this.lang, ""),
            "control": {"id":"f339ff2b-0c87-4971-b1b9-e5796c4ab5bc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "89813ab7-b0dd-48eb-9369-0be233b7c715",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/89813ab7-b0dd-48eb-9369-0be233b7c715", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/89813ab7-b0dd-48eb-9369-0be233b7c715/placeHolder", this.lang, ""),
            "control": {"id":"89813ab7-b0dd-48eb-9369-0be233b7c715","controltype":"text","require":false,"className":""}
        },
        {
            "id": "84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName",
            "code": "MomMaterialName(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4/placeHolder", this.lang, ""),
            "control": {"id":"84ba5dc4-d1d1-4e1d-82ba-4abd4fb440c4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6af6d71b-3d7e-4f09-8d46-1113cd3b9850",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications",
            "code": "MomSpecifications(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6af6d71b-3d7e-4f09-8d46-1113cd3b9850", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6af6d71b-3d7e-4f09-8d46-1113cd3b9850/placeHolder", this.lang, ""),
            "control": {"id":"6af6d71b-3d7e-4f09-8d46-1113cd3b9850","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eb51654a-f2ac-4401-ab87-6ba17492fc68",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eb51654a-f2ac-4401-ab87-6ba17492fc68", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eb51654a-f2ac-4401-ab87-6ba17492fc68/placeHolder", this.lang, ""),
            "control": {"id":"eb51654a-f2ac-4401-ab87-6ba17492fc68","controltype":"text","require":false,"className":""}
        },
        {
            "id": "129bb8f1-78b2-4374-9a5f-e622efa0f6c0",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity",
            "code": "MomPeriodValidity(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/129bb8f1-78b2-4374-9a5f-e622efa0f6c0", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/129bb8f1-78b2-4374-9a5f-e622efa0f6c0/placeHolder", this.lang, ""),
            "control": {"id":"129bb8f1-78b2-4374-9a5f-e622efa0f6c0","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomPeriodValidity(MomMaterialId)","endFieldCode":"MomPeriodValidity(MomMaterialId)"}
        },
        {
            "id": "0508eb93-3303-41c5-86e7-3d7dea104dcd",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit",
            "code": "MomUnit(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0508eb93-3303-41c5-86e7-3d7dea104dcd", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0508eb93-3303-41c5-86e7-3d7dea104dcd/placeHolder", this.lang, ""),
            "control": {"id":"0508eb93-3303-41c5-86e7-3d7dea104dcd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "56f91684-7d8c-4682-a512-cc6fcc8d88f0",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity",
            "code": "MomQuantity(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/56f91684-7d8c-4682-a512-cc6fcc8d88f0", this.lang, "数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/56f91684-7d8c-4682-a512-cc6fcc8d88f0/placeHolder", this.lang, ""),
            "control": {"id":"56f91684-7d8c-4682-a512-cc6fcc8d88f0","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "9c815714-0d86-4a5e-b300-d618edbabe72",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime",
            "code": "MomOverdueTime(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9c815714-0d86-4a5e-b300-d618edbabe72", this.lang, "超期时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9c815714-0d86-4a5e-b300-d618edbabe72/placeHolder", this.lang, ""),
            "control": {"id":"9c815714-0d86-4a5e-b300-d618edbabe72","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomOverdueTime(MomMaterialId)","endFieldCode":"MomOverdueTime(MomMaterialId)"}
        },
        {
            "id": "6ae2726f-0a07-4f59-b3cd-cd366b0f368a",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber",
            "code": "MomJobNumber(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6ae2726f-0a07-4f59-b3cd-cd366b0f368a", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6ae2726f-0a07-4f59-b3cd-cd366b0f368a/placeHolder", this.lang, ""),
            "control": {"id":"6ae2726f-0a07-4f59-b3cd-cd366b0f368a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "717e7e2a-35a4-4107-a099-0708b3a5684b",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode",
            "code": "MomInspectionCode(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/717e7e2a-35a4-4107-a099-0708b3a5684b", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/717e7e2a-35a4-4107-a099-0708b3a5684b/placeHolder", this.lang, ""),
            "control": {"id":"717e7e2a-35a4-4107-a099-0708b3a5684b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "42e008a2-ebd4-4b17-8367-84dae8b47263",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime",
            "code": "MomDistributionTime(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/42e008a2-ebd4-4b17-8367-84dae8b47263", this.lang, "发放时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/42e008a2-ebd4-4b17-8367-84dae8b47263/placeHolder", this.lang, ""),
            "control": {"id":"42e008a2-ebd4-4b17-8367-84dae8b47263","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDistributionTime(MomMaterialId)","endFieldCode":"MomDistributionTime(MomMaterialId)"}
        },
        {
            "id": "5cdb6840-2548-4f90-bff1-90d5e02bfdc5",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit",
            "code": "MomInventoryUpperLimit(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5cdb6840-2548-4f90-bff1-90d5e02bfdc5", this.lang, "库存上限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5cdb6840-2548-4f90-bff1-90d5e02bfdc5/placeHolder", this.lang, ""),
            "control": {"id":"5cdb6840-2548-4f90-bff1-90d5e02bfdc5","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "957617dc-4e85-4021-adc5-1ea72736378f",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit",
            "code": "MomInventoryLowerLimit(MomMaterialId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/957617dc-4e85-4021-adc5-1ea72736378f", this.lang, "库存下限"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/957617dc-4e85-4021-adc5-1ea72736378f/placeHolder", this.lang, ""),
            "control": {"id":"957617dc-4e85-4021-adc5-1ea72736378f","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "aeca1cdd-f08c-476d-8b69-fa437c0a9d53",
            "labelCode": "MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation(MomGoodsAllocationId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/aeca1cdd-f08c-476d-8b69-fa437c0a9d53", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/aeca1cdd-f08c-476d-8b69-fa437c0a9d53/placeHolder", this.lang, ""),
            "control": {"id":"aeca1cdd-f08c-476d-8b69-fa437c0a9d53","controltype":"text","require":false,"className":""}
        },
        {
            "id": "85c4d340-b545-416c-bb7f-38f7c40e14ef",
            "labelCode": "MomDesignatedPeopleId",
            "code": "MomDesignatedPeopleId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/85c4d340-b545-416c-bb7f-38f7c40e14ef", this.lang, "指定人员id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/85c4d340-b545-416c-bb7f-38f7c40e14ef/placeHolder", this.lang, ""),
            "control": {"id":"85c4d340-b545-416c-bb7f-38f7c40e14ef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1dcc5060-d422-4943-b470-4191be47f71f",
            "labelCode": "MomInventoryState",
            "code": "MomInventoryState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f", this.lang, "盘点状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/0", this.lang, "未盘点")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/1", this.lang, "盘点中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/2", this.lang, "已完成")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/3", this.lang, "提交待审核")
                    }]
            }
        },
        {
            "id": "17d9043e-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"17d9043e-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "17d9043e-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"17d9043e-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "17d9043e-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"17d9043e-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "17d9043e-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/17d9043e-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"17d9043e-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe", this.lang, "数据状态（0：有效 1：无效）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/83d7f5d7-a336-4ca0-89af-9fd9bb85d6fe/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "45e5a717-a811-42e4-ba6b-d06c47a951a8",
            "labelCode": "MomDesignatedPeopleName",
            "code": "MomDesignatedPeopleName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/45e5a717-a811-42e4-ba6b-d06c47a951a8", this.lang, "指定人员名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/45e5a717-a811-42e4-ba6b-d06c47a951a8/placeHolder", this.lang, ""),
            "control": {"id":"45e5a717-a811-42e4-ba6b-d06c47a951a8","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "50162d97-e836-44c0-935a-62560fb2beff",
            "labelCode": "MomTaskCode",
            "code": "MomTaskCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/50162d97-e836-44c0-935a-62560fb2beff", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/50162d97-e836-44c0-935a-62560fb2beff/placeHolder", this.lang, ""),
            "control": {"id":"50162d97-e836-44c0-935a-62560fb2beff","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1dcc5060-d422-4943-b470-4191be47f71f",
            "labelCode": "MomInventoryState",
            "code": "MomInventoryState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f", this.lang, "盘点状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/0", this.lang, "未盘点")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/1", this.lang, "盘点中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/2", this.lang, "已完成")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/1dcc5060-d422-4943-b470-4191be47f71f/control/enumValues/3", this.lang, "提交待审核")
                    }]
            }
        }]
                
                
}