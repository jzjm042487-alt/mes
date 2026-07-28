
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

import { Modalcontainer6460ljrkwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer6460ljrkwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer6460ljrkwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer6460ljrkwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer6460ljrkwhmomManufacturersLookupPickingHandler } from '../../viewmodels/handlers/mommanufacturerslookuppickinghandler';
import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJRKWH-z71z-component_ljrkwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6460ljrkwhDGMOMLJCRKSYMRepository },
        Modalcontainer6460ljrkwhLangService,
        { provide: NAMESPACE, useValue: 'LJRKWH-z71z-component_ljrkwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6460ljrkwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6460ljrkwhBasicFormViewmodelUIState },
        LJRKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer6460ljrkwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6460ljrkwhmomManufacturersLookupPickingHandler, multi: true },
        ]
})
export class Modalcontainer6460ljrkwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib')
    momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib: LookupGridComponent;
            
    @ViewChild('momManufacturers_7fd9872b_yzbh')
    momManufacturers_7fd9872b_yzbh: LookupGridComponent;
            
    @ViewChild('momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox')
    momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox: LookupGridComponent;
            
    @ViewChild('momHandledBy_MomHandledBy_Name_3eed1d08_1rll')
    momHandledBy_MomHandledBy_Name_3eed1d08_1rll: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer6460ljrkwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6460ljrkwhLangService,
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
        this.componentManagerService.appendControl('momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib', this.momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib);
        this.componentManagerService.appendControl('momManufacturers_7fd9872b_yzbh', this.momManufacturers_7fd9872b_yzbh);
        this.componentManagerService.appendControl('momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox', this.momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox);
        this.componentManagerService.appendControl('momHandledBy_MomHandledBy_Name_3eed1d08_1rll', this.momHandledBy_MomHandledBy_Name_3eed1d08_1rll);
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
    momManufacturers7fd9872bYzbhLookupPicking = (data) => {
        return this.viewModel.momManufacturersLookupPicking.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_6460_ljrkwh_Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_6460_ljrkwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseIdMomWarehouseIdMomWarehouseName34f3e880u9ibDialogTitle = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib/dialogTitle", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ibQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomManufacturers7fd9872byzbhDialogTitle = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momManufacturers_7fd9872b_yzbh/dialogTitle", this.lang, "");
    momManufacturers_7fd9872b_yzbh_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momManufacturers_7fd9872b_yzbh/placeHolder", this.lang, "");
    momManufacturers_7fd9872b_yzbhQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomProductionPlanMomProductionPlanmomJobNumberb26c013f4loxDialogTitle = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox/dialogTitle", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4loxQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomHandledByMomHandledByName3eed1d081rllDialogTitle = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momHandledBy_MomHandledBy_Name_3eed1d08_1rll/dialogTitle", this.lang, "");
    momHandledBy_MomHandledBy_Name_3eed1d08_1rll_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_LookupEdit/momHandledBy_MomHandledBy_Name_3eed1d08_1rll/placeHolder", this.lang, "");
    momHandledBy_MomHandledBy_Name_3eed1d08_1rllQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momTotalNumber_f7752510_czbi_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_NumericBox/momTotalNumber_f7752510_czbi/placeHolder", this.lang, "");
    momTotalNumberF7752510CzbiTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momDocumentTime_e41db02d_1h1d_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_DateBox/momDocumentTime_e41db02d_1h1d/placeHolder", this.lang, "");
    momDocumentType_d10633e0_yc2wEnumData = [
        {
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_EnumField/momDocumentType_d10633e0_yc2w/enumData/0", this.lang, "正常入库"),
            "value": "0"
        }
    ];
    momDocumentType_d10633e0_yc2w_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_EnumField/momDocumentType_d10633e0_yc2w/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1_PlaceHolder = this.langService.transform("modalcontainer_6460_ljrkwh_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1/placeHolder", this.lang, "");
}