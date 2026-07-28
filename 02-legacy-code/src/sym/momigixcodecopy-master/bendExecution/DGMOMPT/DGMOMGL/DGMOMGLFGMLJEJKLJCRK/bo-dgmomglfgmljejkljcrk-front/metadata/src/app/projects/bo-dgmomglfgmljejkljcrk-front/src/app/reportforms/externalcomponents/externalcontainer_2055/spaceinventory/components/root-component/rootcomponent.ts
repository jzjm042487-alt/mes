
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
import { Externalcontainer2055spaceinventoryEventDeclaration } from '../../events/event';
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
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Externalcontainer2055spaceinventoryRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBRepository } from '../../models/dgmomglsymljcrkbbrepository';
import { Externalcontainer2055spaceinventoryLangService } from '../../lang/lang-pipe';

import { Externalcontainer2055spaceinventoryRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Externalcontainer2055spaceinventoryRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Externalcontainer2055spaceinventoryRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Externalcontainer2055spaceinventoryLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Externalcontainer2055spaceinventorySearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Externalcontainer2055spaceinventoryRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Externalcontainer2055spaceinventoryAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Externalcontainer2055spaceinventoryView1Handler } from '../../viewmodels/handlers/view1handler';
import { Externalcontainer2055spaceinventoryEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Externalcontainer2055spaceinventoryRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Externalcontainer2055spaceinventoryFilter1Handler } from '../../viewmodels/handlers/filter1handler';
import { Externalcontainer2055spaceinventoryrootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { Externalcontainer2055spaceinventoryrootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { SpaceInventoryFrmControllerService as SpaceInventoryFrmControllerService1 } from '../../services/spaceinventory_frm_controller';
import { Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBProxy } from '../../models/dgmomglsymljcrkbbproxy';
import { Modalcontainer5640movestorewhRootComponent } from '../../externalcomponents/modalcontainer_5640/movestorewh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_5640' : Modalcontainer5640movestorewhRootComponent
}

declare var System: any;
@Component({
    selector: 'app-spaceinventoryw2amcomponentspaceinventoryrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'SpaceInventory-w2am-component_spaceinventory_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBRepository },
        Externalcontainer2055spaceinventoryLangService,
        { provide: NAMESPACE, useValue: 'SpaceInventory-w2am-component_spaceinventory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Externalcontainer2055spaceinventoryRootViewmodelForm },
        { provide: StateMachine, useClass: Externalcontainer2055spaceinventoryRootViewmodelStateMachine },
        { provide: UIState, useClass: Externalcontainer2055spaceinventoryRootViewmodelUIState },
        SpaceInventoryFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '62c8435f-fb8e-460d-9100-66bef01f8534' },
        Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBProxy,
        Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBRepository,
        { provide: ViewModel, useClass: Externalcontainer2055spaceinventoryRootViewmodel },
        { provide: Declaration, useClass: Externalcontainer2055spaceinventoryEventDeclaration },
        { provide: TranslateToken, useExisting: Externalcontainer2055spaceinventoryLangService },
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

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventorySearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryrootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2055spaceinventoryrootviewmodelmymethod1Handler, multi: true },
        ]
})
export class Externalcontainer2055spaceinventoryRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Externalcontainer2055spaceinventoryRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Externalcontainer2055spaceinventoryLangService,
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
        "text": this.langService.transform("externalcontainer_2055_spaceinventory_button-add", this.lang, "新增"),
        "resourceId": "externalcontainer_2055_spaceinventory_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("externalcontainer_2055_spaceinventory_button-edit", this.lang, "编辑"),
        "resourceId": "externalcontainer_2055_spaceinventory_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("externalcontainer_2055_spaceinventory_button-view", this.lang, "查看"),
        "resourceId": "externalcontainer_2055_spaceinventory_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("externalcontainer_2055_spaceinventory_button-delete", this.lang, "删除"),
        "resourceId": "externalcontainer_2055_spaceinventory_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-18cz",
        "text": this.langService.transform("externalcontainer_2055_spaceinventory_toolBarItem-18cz", this.lang, "移库"),
        "resourceId": "externalcontainer_2055_spaceinventory_toolBarItem-18cz",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": true,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'toolBarItem-18cz': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': false,
        'button-view': false,
        'button-delete': false,
        'toolBarItem-18cz': true,
    };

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
                this.viewModel.Remove1(args);
                break;
            case 'toolBarItem-18cz': 
                this.viewModel.rootviewmodelmymethod1(args);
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
    SectionqueryschemesectionMainTitle = this.langService.transform("externalcontainer_2055_spaceinventory_Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("externalcontainer_2055_spaceinventory_Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("externalcontainer_2055_spaceinventory_query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "b81918a1-78aa-423f-9f56-199ff897023e",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b81918a1-78aa-423f-9f56-199ff897023e", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b81918a1-78aa-423f-9f56-199ff897023e/placeHolder", this.lang, ""),
            "control": {"id":"b81918a1-78aa-423f-9f56-199ff897023e","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "7cbcf175-26a3-4943-a6b3-f39b49e4eb06",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/7cbcf175-26a3-4943-a6b3-f39b49e4eb06", this.lang, "版本"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/7cbcf175-26a3-4943-a6b3-f39b49e4eb06/placeHolder", this.lang, ""),
            "control": {"id":"7cbcf175-26a3-4943-a6b3-f39b49e4eb06","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "2f2df651-8376-43ca-b2b7-a20306bd6cb9",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9", this.lang, "仓库id"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/2f2df651-8376-43ca-b2b7-a20306bd6cb9/placeHolder", this.lang, ""),
            "control": {"id":"2f2df651-8376-43ca-b2b7-a20306bd6cb9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fec068c3-2a3b-4028-a6b7-c3e65aabdcfd",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/fec068c3-2a3b-4028-a6b7-c3e65aabdcfd", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/fec068c3-2a3b-4028-a6b7-c3e65aabdcfd/placeHolder", this.lang, ""),
            "control": {"id":"fec068c3-2a3b-4028-a6b7-c3e65aabdcfd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "229861ac-59ad-4498-8003-190d41195711",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/229861ac-59ad-4498-8003-190d41195711", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/229861ac-59ad-4498-8003-190d41195711/placeHolder", this.lang, ""),
            "control": {"id":"229861ac-59ad-4498-8003-190d41195711","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e01bdc0b-f79d-46dd-8cac-08c09c1acdf9",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/e01bdc0b-f79d-46dd-8cac-08c09c1acdf9", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/e01bdc0b-f79d-46dd-8cac-08c09c1acdf9/placeHolder", this.lang, ""),
            "control": {"id":"e01bdc0b-f79d-46dd-8cac-08c09c1acdf9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2d026127-62e0-4b7c-b757-aa713ac7482f",
            "labelCode": "MomReservoirArea.MomReservoirArea",
            "code": "MomReservoirArea",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f", this.lang, "库区id"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/2d026127-62e0-4b7c-b757-aa713ac7482f/placeHolder", this.lang, ""),
            "control": {"id":"2d026127-62e0-4b7c-b757-aa713ac7482f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e72eb7e3-9d3d-4173-8486-84690390fe5b",
            "labelCode": "MomReservoirArea.MomReservoirArea_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/e72eb7e3-9d3d-4173-8486-84690390fe5b", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/e72eb7e3-9d3d-4173-8486-84690390fe5b/placeHolder", this.lang, ""),
            "control": {"id":"e72eb7e3-9d3d-4173-8486-84690390fe5b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6cec0807-d52d-4eef-b21a-94415b77bc58",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/6cec0807-d52d-4eef-b21a-94415b77bc58", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/6cec0807-d52d-4eef-b21a-94415b77bc58/placeHolder", this.lang, ""),
            "control": {"id":"6cec0807-d52d-4eef-b21a-94415b77bc58","controltype":"text","require":false,"className":""}
        },
        {
            "id": "90ed12d0-42a0-4761-8a7e-9a3146197ec2",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/90ed12d0-42a0-4761-8a7e-9a3146197ec2", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/90ed12d0-42a0-4761-8a7e-9a3146197ec2/placeHolder", this.lang, ""),
            "control": {"id":"90ed12d0-42a0-4761-8a7e-9a3146197ec2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "87260772-7de2-47f4-ac90-6f98722f6b98",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/87260772-7de2-47f4-ac90-6f98722f6b98/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
        },
        {
            "id": "c130bc53-01e1-48f9-b388-e56882a1e678",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678", this.lang, "入库货位"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/c130bc53-01e1-48f9-b388-e56882a1e678/placeHolder", this.lang, ""),
            "control": {"id":"c130bc53-01e1-48f9-b388-e56882a1e678","controltype":"text","require":false,"className":""}
        },
        {
            "id": "769bcb8d-ee20-4f3e-9ca4-7509c3373f76",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/769bcb8d-ee20-4f3e-9ca4-7509c3373f76", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/769bcb8d-ee20-4f3e-9ca4-7509c3373f76/placeHolder", this.lang, ""),
            "control": {"id":"769bcb8d-ee20-4f3e-9ca4-7509c3373f76","controltype":"text","require":false,"className":""}
        },
        {
            "id": "07f156ba-b566-466e-9f34-c80ef77a6c1f",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/07f156ba-b566-466e-9f34-c80ef77a6c1f", this.lang, "货位"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/07f156ba-b566-466e-9f34-c80ef77a6c1f/placeHolder", this.lang, ""),
            "control": {"id":"07f156ba-b566-466e-9f34-c80ef77a6c1f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8defe892-1072-4537-912a-73e1b8c61347",
            "labelCode": "MomProductionPlan.MomProductionPlan",
            "code": "MomProductionPlan",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347", this.lang, "生产计划id"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/8defe892-1072-4537-912a-73e1b8c61347/placeHolder", this.lang, ""),
            "control": {"id":"8defe892-1072-4537-912a-73e1b8c61347","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d65d5ad7-9c08-49ff-8885-8c3e2de0f49c",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/d65d5ad7-9c08-49ff-8885-8c3e2de0f49c", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/d65d5ad7-9c08-49ff-8885-8c3e2de0f49c/placeHolder", this.lang, ""),
            "control": {"id":"d65d5ad7-9c08-49ff-8885-8c3e2de0f49c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "92ab420d-943f-4462-9ab7-851561e3a950",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/92ab420d-943f-4462-9ab7-851561e3a950", this.lang, "工号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/92ab420d-943f-4462-9ab7-851561e3a950/placeHolder", this.lang, ""),
            "control": {"id":"92ab420d-943f-4462-9ab7-851561e3a950","controltype":"text","require":false,"className":""}
        },
        {
            "id": "25be7e0f-a2b1-40c4-8b9c-2f374311fd4b",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/25be7e0f-a2b1-40c4-8b9c-2f374311fd4b", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/25be7e0f-a2b1-40c4-8b9c-2f374311fd4b/placeHolder", this.lang, ""),
            "control": {"id":"25be7e0f-a2b1-40c4-8b9c-2f374311fd4b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b9020b98-748a-4dab-9bbd-688a920e847d",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b9020b98-748a-4dab-9bbd-688a920e847d", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b9020b98-748a-4dab-9bbd-688a920e847d/placeHolder", this.lang, ""),
            "control": {"id":"b9020b98-748a-4dab-9bbd-688a920e847d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "aa137326-0e36-45dd-b365-4e1b7ad4a8c5",
            "labelCode": "MomPartList.MomPartList",
            "code": "MomPartList",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5", this.lang, "零件清单id"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/aa137326-0e36-45dd-b365-4e1b7ad4a8c5/placeHolder", this.lang, ""),
            "control": {"id":"aa137326-0e36-45dd-b365-4e1b7ad4a8c5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "df2bb42f-7bd9-4dea-91a4-61c6b9cddba2",
            "labelCode": "MomPartList.MomPartList_ID",
            "code": "ID",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/df2bb42f-7bd9-4dea-91a4-61c6b9cddba2", this.lang, "主键"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/df2bb42f-7bd9-4dea-91a4-61c6b9cddba2/placeHolder", this.lang, ""),
            "control": {"id":"df2bb42f-7bd9-4dea-91a4-61c6b9cddba2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7285b9e2-917a-4521-9fc4-46f2b6c20ced",
            "labelCode": "MomPartList.MomPartList_Farm",
            "code": "Farm",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/7285b9e2-917a-4521-9fc4-46f2b6c20ced", this.lang, "出产车间"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/7285b9e2-917a-4521-9fc4-46f2b6c20ced/placeHolder", this.lang, ""),
            "control": {"id":"7285b9e2-917a-4521-9fc4-46f2b6c20ced","controltype":"text","require":false,"className":""}
        },
        {
            "id": "65bb48d7-5cef-48b5-96a5-af25f0ce0a9d",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/65bb48d7-5cef-48b5-96a5-af25f0ce0a9d", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/65bb48d7-5cef-48b5-96a5-af25f0ce0a9d/placeHolder", this.lang, ""),
            "control": {"id":"65bb48d7-5cef-48b5-96a5-af25f0ce0a9d","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "4d91eedb-bc28-4a5c-8712-02de50e4fba9",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/4d91eedb-bc28-4a5c-8712-02de50e4fba9", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/4d91eedb-bc28-4a5c-8712-02de50e4fba9/placeHolder", this.lang, ""),
            "control": {"id":"4d91eedb-bc28-4a5c-8712-02de50e4fba9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "12dae13d-c269-48d5-b205-5663d5df04df",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/12dae13d-c269-48d5-b205-5663d5df04df", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/12dae13d-c269-48d5-b205-5663d5df04df/placeHolder", this.lang, ""),
            "control": {"id":"12dae13d-c269-48d5-b205-5663d5df04df","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a28b8bf1-4e2f-4ca8-97e1-67761ed76ee2",
            "labelCode": "MomPartList.MomPartList_Qty",
            "code": "Qty",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/a28b8bf1-4e2f-4ca8-97e1-67761ed76ee2", this.lang, "数量"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/a28b8bf1-4e2f-4ca8-97e1-67761ed76ee2/placeHolder", this.lang, ""),
            "control": {"id":"a28b8bf1-4e2f-4ca8-97e1-67761ed76ee2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "75239981-88a5-45ba-8ca1-65614e1b57a3",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/75239981-88a5-45ba-8ca1-65614e1b57a3", this.lang, "材料"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/75239981-88a5-45ba-8ca1-65614e1b57a3/placeHolder", this.lang, ""),
            "control": {"id":"75239981-88a5-45ba-8ca1-65614e1b57a3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "693e3a60-f6b0-4234-959b-b8998996e93e",
            "labelCode": "MomPartList.MomPartList_SingleWeight",
            "code": "SingleWeight",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/693e3a60-f6b0-4234-959b-b8998996e93e", this.lang, "单重"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/693e3a60-f6b0-4234-959b-b8998996e93e/placeHolder", this.lang, ""),
            "control": {"id":"693e3a60-f6b0-4234-959b-b8998996e93e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "521528ff-80b1-4406-b9ed-0df9b06bd832",
            "labelCode": "MomPartList.MomPartList_Diameter",
            "code": "Diameter",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/521528ff-80b1-4406-b9ed-0df9b06bd832", this.lang, "直径"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/521528ff-80b1-4406-b9ed-0df9b06bd832/placeHolder", this.lang, ""),
            "control": {"id":"521528ff-80b1-4406-b9ed-0df9b06bd832","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b2c8bb36-26d1-4e54-a9b4-08860caf0a68",
            "labelCode": "MomPartList.MomPartList_WallThick",
            "code": "WallThick",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b2c8bb36-26d1-4e54-a9b4-08860caf0a68", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b2c8bb36-26d1-4e54-a9b4-08860caf0a68/placeHolder", this.lang, ""),
            "control": {"id":"b2c8bb36-26d1-4e54-a9b4-08860caf0a68","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b398cfc7-2409-4603-aa56-0ae9dcb473b2",
            "labelCode": "MomPartList.MomPartList_Len",
            "code": "Len",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b398cfc7-2409-4603-aa56-0ae9dcb473b2", this.lang, "长度"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b398cfc7-2409-4603-aa56-0ae9dcb473b2/placeHolder", this.lang, ""),
            "control": {"id":"b398cfc7-2409-4603-aa56-0ae9dcb473b2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "deb17f70-f4a8-45ae-a680-5caddbbdeb7a",
            "labelCode": "MomPartList.MomPartList_Width",
            "code": "Width",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/deb17f70-f4a8-45ae-a680-5caddbbdeb7a", this.lang, "宽度"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/deb17f70-f4a8-45ae-a680-5caddbbdeb7a/placeHolder", this.lang, ""),
            "control": {"id":"deb17f70-f4a8-45ae-a680-5caddbbdeb7a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9d02e229-45aa-40fa-af51-8f42cef2e139",
            "labelCode": "MomPartList.MomPartList_Height",
            "code": "Height",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/9d02e229-45aa-40fa-af51-8f42cef2e139", this.lang, "高度"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/9d02e229-45aa-40fa-af51-8f42cef2e139/placeHolder", this.lang, ""),
            "control": {"id":"9d02e229-45aa-40fa-af51-8f42cef2e139","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cc1ce3f3-2fe4-4db4-9255-7e33434bd0c8",
            "labelCode": "MomPartList.MomPartList_BlankSize",
            "code": "BlankSize",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/cc1ce3f3-2fe4-4db4-9255-7e33434bd0c8", this.lang, "下料尺寸"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/cc1ce3f3-2fe4-4db4-9255-7e33434bd0c8/placeHolder", this.lang, ""),
            "control": {"id":"cc1ce3f3-2fe4-4db4-9255-7e33434bd0c8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "75293b16-f7f4-4371-aa7b-0ca5cba446eb",
            "labelCode": "MomPartList.MomPartList_RouteLine",
            "code": "RouteLine",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/75293b16-f7f4-4371-aa7b-0ca5cba446eb", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/75293b16-f7f4-4371-aa7b-0ca5cba446eb/placeHolder", this.lang, ""),
            "control": {"id":"75293b16-f7f4-4371-aa7b-0ca5cba446eb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4b0eb134-f9e0-454e-938f-13088472eca8",
            "labelCode": "MomPartList.MomPartList_Thick",
            "code": "Thick",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/4b0eb134-f9e0-454e-938f-13088472eca8", this.lang, "厚度"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/4b0eb134-f9e0-454e-938f-13088472eca8/placeHolder", this.lang, ""),
            "control": {"id":"4b0eb134-f9e0-454e-938f-13088472eca8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1e36d3fe-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"1e36d3fe-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1e36d3fe-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"1e36d3fe-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "1e36d3fe-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"1e36d3fe-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1e36d3fe-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/1e36d3fe-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"1e36d3fe-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "b5eb28da-3b5a-4219-a02e-b213d9e27c75",
            "labelCode": "MomBoxNo",
            "code": "MomBoxNo",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b5eb28da-3b5a-4219-a02e-b213d9e27c75", this.lang, "箱号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/b5eb28da-3b5a-4219-a02e-b213d9e27c75/placeHolder", this.lang, ""),
            "control": {"id":"b5eb28da-3b5a-4219-a02e-b213d9e27c75","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "90ed12d0-42a0-4761-8a7e-9a3146197ec2",
            "labelCode": "MomReservoirArea.MomReservoirArea_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/90ed12d0-42a0-4761-8a7e-9a3146197ec2", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/90ed12d0-42a0-4761-8a7e-9a3146197ec2/placeHolder", this.lang, ""),
            "control": {"id":"90ed12d0-42a0-4761-8a7e-9a3146197ec2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "229861ac-59ad-4498-8003-190d41195711",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/229861ac-59ad-4498-8003-190d41195711", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/229861ac-59ad-4498-8003-190d41195711/placeHolder", this.lang, ""),
            "control": {"id":"229861ac-59ad-4498-8003-190d41195711","controltype":"text","require":false,"className":""}
        },
        {
            "id": "07f156ba-b566-466e-9f34-c80ef77a6c1f",
            "labelCode": "MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/07f156ba-b566-466e-9f34-c80ef77a6c1f", this.lang, "货位"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/07f156ba-b566-466e-9f34-c80ef77a6c1f/placeHolder", this.lang, ""),
            "control": {"id":"07f156ba-b566-466e-9f34-c80ef77a6c1f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "92ab420d-943f-4462-9ab7-851561e3a950",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/92ab420d-943f-4462-9ab7-851561e3a950", this.lang, "工号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/92ab420d-943f-4462-9ab7-851561e3a950/placeHolder", this.lang, ""),
            "control": {"id":"92ab420d-943f-4462-9ab7-851561e3a950","controltype":"text","require":false,"className":""}
        },
        {
            "id": "25be7e0f-a2b1-40c4-8b9c-2f374311fd4b",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/25be7e0f-a2b1-40c4-8b9c-2f374311fd4b", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/25be7e0f-a2b1-40c4-8b9c-2f374311fd4b/placeHolder", this.lang, ""),
            "control": {"id":"25be7e0f-a2b1-40c4-8b9c-2f374311fd4b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "12dae13d-c269-48d5-b205-5663d5df04df",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/12dae13d-c269-48d5-b205-5663d5df04df", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/12dae13d-c269-48d5-b205-5663d5df04df/placeHolder", this.lang, ""),
            "control": {"id":"12dae13d-c269-48d5-b205-5663d5df04df","controltype":"text","require":false,"className":""}
        },
        {
            "id": "65bb48d7-5cef-48b5-96a5-af25f0ce0a9d",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/65bb48d7-5cef-48b5-96a5-af25f0ce0a9d", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/65bb48d7-5cef-48b5-96a5-af25f0ce0a9d/placeHolder", this.lang, ""),
            "control": {"id":"65bb48d7-5cef-48b5-96a5-af25f0ce0a9d","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "4d91eedb-bc28-4a5c-8712-02de50e4fba9",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/4d91eedb-bc28-4a5c-8712-02de50e4fba9", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/4d91eedb-bc28-4a5c-8712-02de50e4fba9/placeHolder", this.lang, ""),
            "control": {"id":"4d91eedb-bc28-4a5c-8712-02de50e4fba9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "75239981-88a5-45ba-8ca1-65614e1b57a3",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/75239981-88a5-45ba-8ca1-65614e1b57a3", this.lang, "材料"),
            "placeHolder": this.langService.transform("externalcontainer_2055_spaceinventory_QueryScheme/query-scheme-1/75239981-88a5-45ba-8ca1-65614e1b57a3/placeHolder", this.lang, ""),
            "control": {"id":"75239981-88a5-45ba-8ca1-65614e1b57a3","controltype":"text","require":false,"className":""}
        }]
                
                
}