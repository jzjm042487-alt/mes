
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
import { DGMOMGLSYMLJPDRepository } from '../../models/dgmomglsymljpdrepository';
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
import { DGMOMGLSYMLJPDProxy } from '../../models/dgmomglsymljpdproxy';
import { Modalcontainer4053ljpdrwwhRootComponent } from '../../externalcomponents/modalcontainer_4053/ljpdrwwh/components/root-component/rootcomponent';
import { Modalcontainer2550ljpdmxlistRootComponent } from '../../externalcomponents/modalcontainer_2550/ljpdmxlist/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_4053' : Modalcontainer4053ljpdrwwhRootComponent,
    'modalcontainer_2550' : Modalcontainer2550ljpdmxlistRootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMLJPDRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        DGMOMGLSYMLJPDProxy,
        DGMOMGLSYMLJPDRepository,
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
        { provide: FORM_ID, useValue: "f837aab5-9348-47cf-979c-36fcffdd88a5" },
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
            'button-add': true,
            'button-edit': false,
            'button-view': false,
            'button-delete': false,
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
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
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
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "筛选");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "f7fcd6d0-9f9e-4341-8029-1271c9d638bc",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f7fcd6d0-9f9e-4341-8029-1271c9d638bc", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f7fcd6d0-9f9e-4341-8029-1271c9d638bc/placeHolder", this.lang, ""),
            "control": {"id":"f7fcd6d0-9f9e-4341-8029-1271c9d638bc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "12a42c22-d6d5-47dc-a119-ee7ba465cdc7",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/12a42c22-d6d5-47dc-a119-ee7ba465cdc7", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/12a42c22-d6d5-47dc-a119-ee7ba465cdc7/placeHolder", this.lang, ""),
            "control": {"id":"12a42c22-d6d5-47dc-a119-ee7ba465cdc7","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "1142ad0b-9e83-434f-9506-0b8b800809f9",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1142ad0b-9e83-434f-9506-0b8b800809f9", this.lang, "盘点编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1142ad0b-9e83-434f-9506-0b8b800809f9/placeHolder", this.lang, ""),
            "control": {"id":"1142ad0b-9e83-434f-9506-0b8b800809f9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "54d8099f-1568-4009-9a6c-25a6a627d795",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/54d8099f-1568-4009-9a6c-25a6a627d795", this.lang, "仓库ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/54d8099f-1568-4009-9a6c-25a6a627d795/placeHolder", this.lang, ""),
            "control": {"id":"54d8099f-1568-4009-9a6c-25a6a627d795","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f0ff482b-2b96-413f-ae72-b8b555538342",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f0ff482b-2b96-413f-ae72-b8b555538342", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f0ff482b-2b96-413f-ae72-b8b555538342/placeHolder", this.lang, ""),
            "control": {"id":"f0ff482b-2b96-413f-ae72-b8b555538342","controltype":"text","require":false,"className":""}
        },
        {
            "id": "401cad20-ea02-4052-9275-7dfc9208747a",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/401cad20-ea02-4052-9275-7dfc9208747a", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/401cad20-ea02-4052-9275-7dfc9208747a/placeHolder", this.lang, ""),
            "control": {"id":"401cad20-ea02-4052-9275-7dfc9208747a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "46ae7d67-9d39-4a04-9180-4e0153afafff",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/46ae7d67-9d39-4a04-9180-4e0153afafff", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/46ae7d67-9d39-4a04-9180-4e0153afafff/placeHolder", this.lang, ""),
            "control": {"id":"46ae7d67-9d39-4a04-9180-4e0153afafff","controltype":"text","require":false,"className":""}
        },
        {
            "id": "05ba8fb3-094e-4d30-a78d-9e999078d9bb",
            "labelCode": "MomReservoirArea.MomReservoirArea",
            "code": "MomReservoirArea",
            "name": this.langService.transform("QueryScheme/query-scheme-1/05ba8fb3-094e-4d30-a78d-9e999078d9bb", this.lang, "库区ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/05ba8fb3-094e-4d30-a78d-9e999078d9bb/placeHolder", this.lang, ""),
            "control": {"id":"05ba8fb3-094e-4d30-a78d-9e999078d9bb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3377bc45-f5fe-4313-a2d3-9d6973e9afe9",
            "labelCode": "MomReservoirArea.MomReservoirArea_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3377bc45-f5fe-4313-a2d3-9d6973e9afe9", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3377bc45-f5fe-4313-a2d3-9d6973e9afe9/placeHolder", this.lang, ""),
            "control": {"id":"3377bc45-f5fe-4313-a2d3-9d6973e9afe9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5fc277c4-ed00-4e64-87b3-b596fca86915",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5fc277c4-ed00-4e64-87b3-b596fca86915", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5fc277c4-ed00-4e64-87b3-b596fca86915/placeHolder", this.lang, ""),
            "control": {"id":"5fc277c4-ed00-4e64-87b3-b596fca86915","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7a912e37-825b-481c-bf86-b7e78fb5dc78",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7a912e37-825b-481c-bf86-b7e78fb5dc78", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7a912e37-825b-481c-bf86-b7e78fb5dc78/placeHolder", this.lang, ""),
            "control": {"id":"7a912e37-825b-481c-bf86-b7e78fb5dc78","controltype":"text","require":false,"className":""}
        },
        {
            "id": "906dbcae-c447-44bc-b204-040923040e87",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/906dbcae-c447-44bc-b204-040923040e87", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/906dbcae-c447-44bc-b204-040923040e87/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/906dbcae-c447-44bc-b204-040923040e87/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/906dbcae-c447-44bc-b204-040923040e87/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/906dbcae-c447-44bc-b204-040923040e87/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/906dbcae-c447-44bc-b204-040923040e87/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
        },
        {
            "id": "88df0f1c-a134-4aa8-b50a-92fdf99647e5",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/88df0f1c-a134-4aa8-b50a-92fdf99647e5", this.lang, "货位ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/88df0f1c-a134-4aa8-b50a-92fdf99647e5/placeHolder", this.lang, ""),
            "control": {"id":"88df0f1c-a134-4aa8-b50a-92fdf99647e5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "50deb9e0-dd30-445f-aab5-bd8e5d05e59d",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/50deb9e0-dd30-445f-aab5-bd8e5d05e59d", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/50deb9e0-dd30-445f-aab5-bd8e5d05e59d/placeHolder", this.lang, ""),
            "control": {"id":"50deb9e0-dd30-445f-aab5-bd8e5d05e59d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "40e697a0-5aaa-4a23-81ed-7b5538db5efc",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/40e697a0-5aaa-4a23-81ed-7b5538db5efc", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/40e697a0-5aaa-4a23-81ed-7b5538db5efc/placeHolder", this.lang, ""),
            "control": {"id":"40e697a0-5aaa-4a23-81ed-7b5538db5efc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "da03718f-306f-42f2-9c89-4dfb4a645a85",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/da03718f-306f-42f2-9c89-4dfb4a645a85", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/da03718f-306f-42f2-9c89-4dfb4a645a85/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/da03718f-306f-42f2-9c89-4dfb4a645a85/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/da03718f-306f-42f2-9c89-4dfb4a645a85/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "5d7333d5-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"5d7333d5-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5d7333d5-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"5d7333d5-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "5d7333d5-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"5d7333d5-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5d7333d5-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d7333d5-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"5d7333d5-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "9eb12395-985a-46c2-a13f-a49a4a9cf6df",
            "labelCode": "InventoryProgress",
            "code": "InventoryProgress",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9eb12395-985a-46c2-a13f-a49a4a9cf6df", this.lang, "盘点进度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9eb12395-985a-46c2-a13f-a49a4a9cf6df/placeHolder", this.lang, ""),
            "control": {"id":"9eb12395-985a-46c2-a13f-a49a4a9cf6df","controltype":"text","require":false,"className":""}
        },
        {
            "id": "58221a3f-b31b-4da1-accc-3d3af97258c6",
            "labelCode": "MomEmployee.MomEmployee",
            "code": "MomEmployee",
            "name": this.langService.transform("QueryScheme/query-scheme-1/58221a3f-b31b-4da1-accc-3d3af97258c6", this.lang, "指定人员"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/58221a3f-b31b-4da1-accc-3d3af97258c6/placeHolder", this.lang, ""),
            "control": {"id":"58221a3f-b31b-4da1-accc-3d3af97258c6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f0cc5d82-98c0-4881-a7c2-0ab7fcedf25a",
            "labelCode": "MomEmployee.MomEmployee_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f0cc5d82-98c0-4881-a7c2-0ab7fcedf25a", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f0cc5d82-98c0-4881-a7c2-0ab7fcedf25a/placeHolder", this.lang, ""),
            "control": {"id":"f0cc5d82-98c0-4881-a7c2-0ab7fcedf25a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bf0fd5e2-b0c1-4805-acf1-8fd7f444565b",
            "labelCode": "MomEmployee.MomEmployee_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bf0fd5e2-b0c1-4805-acf1-8fd7f444565b", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bf0fd5e2-b0c1-4805-acf1-8fd7f444565b/placeHolder", this.lang, ""),
            "control": {"id":"bf0fd5e2-b0c1-4805-acf1-8fd7f444565b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "69dc61cf-136c-4bb3-8c32-ef8644d7f2e7",
            "labelCode": "MomEmployee.MomEmployee_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/69dc61cf-136c-4bb3-8c32-ef8644d7f2e7", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/69dc61cf-136c-4bb3-8c32-ef8644d7f2e7/placeHolder", this.lang, ""),
            "control": {"id":"69dc61cf-136c-4bb3-8c32-ef8644d7f2e7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0e077dbc-2f2d-40d4-aeb1-424b38b3e272",
            "labelCode": "MomInventoryState",
            "code": "MomInventoryState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272", this.lang, "盘点状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/control/enumValues/0", this.lang, "未盘点")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/control/enumValues/1", this.lang, "盘点中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/control/enumValues/2", this.lang, "已盘点")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "1142ad0b-9e83-434f-9506-0b8b800809f9",
            "labelCode": "MomCode",
            "code": "MomCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1142ad0b-9e83-434f-9506-0b8b800809f9", this.lang, "盘点编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1142ad0b-9e83-434f-9506-0b8b800809f9/placeHolder", this.lang, ""),
            "control": {"id":"1142ad0b-9e83-434f-9506-0b8b800809f9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "401cad20-ea02-4052-9275-7dfc9208747a",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/401cad20-ea02-4052-9275-7dfc9208747a", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/401cad20-ea02-4052-9275-7dfc9208747a/placeHolder", this.lang, ""),
            "control": {"id":"401cad20-ea02-4052-9275-7dfc9208747a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0e077dbc-2f2d-40d4-aeb1-424b38b3e272",
            "labelCode": "MomInventoryState",
            "code": "MomInventoryState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272", this.lang, "盘点状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/control/enumValues/0", this.lang, "未盘点")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/control/enumValues/1", this.lang, "盘点中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/0e077dbc-2f2d-40d4-aeb1-424b38b3e272/control/enumValues/2", this.lang, "已盘点")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'LJPDList-LJPDMXList-5752357302',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}