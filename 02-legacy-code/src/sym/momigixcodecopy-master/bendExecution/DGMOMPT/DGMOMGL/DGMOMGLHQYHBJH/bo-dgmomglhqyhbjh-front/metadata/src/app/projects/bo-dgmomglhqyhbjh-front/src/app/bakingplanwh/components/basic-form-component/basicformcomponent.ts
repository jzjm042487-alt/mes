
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

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DGMOMGLHQYHBJHRepository } from '../../models/dgmomglhqyhbjhrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { basicformviewmodelnewaddtime1Handler } from '../../viewmodels/handlers/basicformviewmodelnewaddtime1handler';
import { momTeamGroupMomTeamGroupMomTeamNameLookupPickingHandler } from '../../viewmodels/handlers/momteamgroupmomteamgroupmomteamnamelookuppickinghandler';
import { momTemplateIdMomTemplateIdMomTemplateNameBeforeShowHandler } from '../../viewmodels/handlers/momtemplateidmomtemplateidmomtemplatenamebeforeshowhandler';
import { momTemplateIdMomTemplateIdMomTemplateNameFieldValueChangedHandler } from '../../viewmodels/handlers/momtemplateidmomtemplateidmomtemplatenamefieldvaluechangedhandler';
import { momWareHouseMomWareHouseMomWarehouseNameFieldValueChangedHandler } from '../../viewmodels/handlers/momwarehousemomwarehousemomwarehousenamefieldvaluechangedhandler';
import { momWareHouseMomWareHouseMomWarehouseNameBeforeShowHandler } from '../../viewmodels/handlers/momwarehousemomwarehousemomwarehousenamebeforeshowhandler';
import { BakingPlanWHFrmControllerService as BakingPlanWHFrmControllerService1 } from '../../services/bakingplanwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        BakingPlanWHFrmControllerService1,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: basicformviewmodelnewaddtime1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momTeamGroupMomTeamGroupMomTeamNameLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momTemplateIdMomTemplateIdMomTemplateNameBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momTemplateIdMomTemplateIdMomTemplateNameFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momWareHouseMomWareHouseMomWarehouseNameFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momWareHouseMomWareHouseMomWarehouseNameBeforeShowHandler, multi: true },
        ]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momEmployeeID_MomEmployeeID_Name_55c2e024_fbva')
    momEmployeeID_MomEmployeeID_Name_55c2e024_fbva: LookupGridComponent;
            
    @ViewChild('momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz')
    momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz: LookupGridComponent;
            
    @ViewChild('momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4')
    momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4: LookupGridComponent;
            
    @ViewChild('momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo')
    momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo: LookupGridComponent;
            
    @ViewChild('momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm')
    momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: BasicFormViewmodel;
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
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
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
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momEmployeeID_MomEmployeeID_Name_55c2e024_fbva', this.momEmployeeID_MomEmployeeID_Name_55c2e024_fbva);
        this.componentManagerService.appendControl('momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz', this.momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz);
        this.componentManagerService.appendControl('momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4', this.momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4);
        this.componentManagerService.appendControl('momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo', this.momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo);
        this.componentManagerService.appendControl('momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm', this.momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm);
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
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    momEmployeeIDMomEmployeeIDName55c2e024FbvaLookupPicked = (data) => {
        return this.viewModel.momTeamGroupMomTeamGroupMomTeamNameLookupPicking.call(this, data);
    }; 
    momWareHouseMomWareHouseMomWarehouseName4669f41f2wx4LookupPicking = (data) => {
        return this.viewModel.momWareHouseMomWareHouseMomWarehouseNameBeforeShow.call(this, data);
    }; 
    momTemplateIdMomTemplateIdMomTemplateNameC1fb29f9K9rmLookupPicking = (data) => {
        return this.viewModel.momTemplateIdMomTemplateIdMomTemplateNameBeforeShow.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "烘焙计划");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomEmployeeIDMomEmployeeIDName55c2e024fbvaDialogTitle = this.langService.transform("LookupEdit/momEmployeeID_MomEmployeeID_Name_55c2e024_fbva/dialogTitle", this.lang, "");
    momEmployeeID_MomEmployeeID_Name_55c2e024_fbva_PlaceHolder = this.langService.transform("LookupEdit/momEmployeeID_MomEmployeeID_Name_55c2e024_fbva/placeHolder", this.lang, "");
    momEmployeeID_MomEmployeeID_Name_55c2e024_fbvaQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomTeamGroupMomTeamGroupMomTeamName1e0cd6f02gkzDialogTitle = this.langService.transform("LookupEdit/momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz/dialogTitle", this.lang, "");
    momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz_PlaceHolder = this.langService.transform("LookupEdit/momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz/placeHolder", this.lang, "");
    momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkzQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomWareHouseMomWareHouseMomWarehouseName4669f41f2wx4DialogTitle = this.langService.transform("LookupEdit/momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4/dialogTitle", this.lang, "");
    momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4_PlaceHolder = this.langService.transform("LookupEdit/momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4/placeHolder", this.lang, "");
    momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomClassesIdMomClassesIdMomClassesName7311d3b003zoDialogTitle = this.langService.transform("LookupEdit/momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo/dialogTitle", this.lang, "");
    momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo_PlaceHolder = this.langService.transform("LookupEdit/momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo/placeHolder", this.lang, "");
    momClassesId_MomClassesId_MomClassesName_7311d3b0_03zoQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomTemplateIdMomTemplateIdMomTemplateNamec1fb29f9k9rmDialogTitle = this.langService.transform("LookupEdit/momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm/dialogTitle", this.lang, "");
    momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm_PlaceHolder = this.langService.transform("LookupEdit/momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm/placeHolder", this.lang, "");
    momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rmQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momBakingStatus_75b1c2ea_qpboEnumData = [
        {
            "name": this.langService.transform("RadioGroup/momBakingStatus_75b1c2ea_qpbo/0", this.lang, "未烘焙"),
            "value": "0"
            
        },
        {
            "name": this.langService.transform("RadioGroup/momBakingStatus_75b1c2ea_qpbo/1", this.lang, "已烘焙"),
            "value": "1"
            
        },
        {
            "name": this.langService.transform("RadioGroup/momBakingStatus_75b1c2ea_qpbo/2", this.lang, "烘焙中"),
            "value": "2"
            
        },
        {
            "name": this.langService.transform("RadioGroup/momBakingStatus_75b1c2ea_qpbo/3", this.lang, "已撤销"),
            "value": "3"
            
        }
    ]
    momTime_762361fe_dmg6_PlaceHolder = this.langService.transform("DateBox/momTime_762361fe_dmg6/placeHolder", this.lang, "");
    momCode_aeab7bcc_ild5_PlaceHolder = this.langService.transform("TextBox/momCode_aeab7bcc_ild5/placeHolder", this.lang, "");
}