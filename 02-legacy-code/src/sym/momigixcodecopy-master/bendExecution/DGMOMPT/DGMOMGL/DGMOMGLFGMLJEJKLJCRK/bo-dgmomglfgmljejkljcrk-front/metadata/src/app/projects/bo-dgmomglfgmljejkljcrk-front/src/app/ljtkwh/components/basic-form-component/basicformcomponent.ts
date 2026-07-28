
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
import { DGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMLJCRKSYMRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m')
    momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m: LookupGridComponent;
            
    @ViewChild('momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si')
    momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si: LookupGridComponent;
            
    @ViewChild('momHandledBy_MomHandledBy_Name_a2d776bf_mbkw')
    momHandledBy_MomHandledBy_Name_a2d776bf_mbkw: LookupGridComponent;
            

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
        this.componentManagerService.appendControl('momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m', this.momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m);
        this.componentManagerService.appendControl('momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si', this.momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si);
        this.componentManagerService.appendControl('momHandledBy_MomHandledBy_Name_a2d776bf_mbkw', this.momHandledBy_MomHandledBy_Name_a2d776bf_mbkw);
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
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseIdMomWarehouseIdMomWarehouseName0553d39dv25mDialogTitle = this.langService.transform("LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m/dialogTitle", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m_PlaceHolder = this.langService.transform("LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25mQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomProductionPlanMomProductionPlanmomJobNumberfcfc14d7l9siDialogTitle = this.langService.transform("LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si/dialogTitle", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si_PlaceHolder = this.langService.transform("LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9siQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomHandledByMomHandledByNamea2d776bfmbkwDialogTitle = this.langService.transform("LookupEdit/momHandledBy_MomHandledBy_Name_a2d776bf_mbkw/dialogTitle", this.lang, "");
    momHandledBy_MomHandledBy_Name_a2d776bf_mbkw_PlaceHolder = this.langService.transform("LookupEdit/momHandledBy_MomHandledBy_Name_a2d776bf_mbkw/placeHolder", this.lang, "");
    momHandledBy_MomHandledBy_Name_a2d776bf_mbkwQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momTotalNumber_912b73d1_pa7w_PlaceHolder = this.langService.transform("NumericBox/momTotalNumber_912b73d1_pa7w/placeHolder", this.lang, "");
    momTotalNumber912b73d1Pa7wTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momDocumentTime_28ec3128_18v6_PlaceHolder = this.langService.transform("DateBox/momDocumentTime_28ec3128_18v6/placeHolder", this.lang, "");
    momDocumentType_99524d13_qis8EnumData = [
        {
            "name": this.langService.transform("EnumField/momDocumentType_99524d13_qis8/enumData/3", this.lang, "退库"),
            "value": "3"
        }
    ];
    momDocumentType_99524d13_qis8_PlaceHolder = this.langService.transform("EnumField/momDocumentType_99524d13_qis8/placeHolder", this.lang, "");
    momReturnNumber_8091463d_h74t_PlaceHolder = this.langService.transform("TextBox/momReturnNumber_8091463d_h74t/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j_PlaceHolder = this.langService.transform("TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x_PlaceHolder = this.langService.transform("TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x/placeHolder", this.lang, "");
}