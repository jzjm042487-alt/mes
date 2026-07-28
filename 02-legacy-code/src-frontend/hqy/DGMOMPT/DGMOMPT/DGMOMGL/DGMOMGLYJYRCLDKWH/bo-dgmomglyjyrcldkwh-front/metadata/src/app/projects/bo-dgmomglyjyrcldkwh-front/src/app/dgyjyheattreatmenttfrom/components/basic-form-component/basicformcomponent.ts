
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
import { DgYjyheatTreatmentRepository } from '../../models/dgyjyheattreatmentrepository';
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
        { provide: Repository, useExisting: DgYjyheatTreatmentRepository },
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
    @ViewChild('momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn')
    momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn: LookupGridComponent;
            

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
        this.componentManagerService.appendControl('momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn', this.momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn);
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
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWorkshopMomWorkshopMomFactoryNameda8996605wsnDialogTitle = this.langService.transform("LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/dialogTitle", this.lang, "");
    momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn_PlaceHolder = this.langService.transform("LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder", this.lang, "");
    momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsnQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momHeatPreservation_0797d3ec_y2dg_PlaceHolder = this.langService.transform("NumericBox/momHeatPreservation_0797d3ec_y2dg/placeHolder", this.lang, "");
    momHeatPreservation0797d3ecY2dgTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    momLowerLimit_c2298afb_ie24_PlaceHolder = this.langService.transform("NumericBox/momLowerLimit_c2298afb_ie24/placeHolder", this.lang, "");
    momLowerLimitC2298afbIe24TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    momUpperLimit_85003dff_5w40_PlaceHolder = this.langService.transform("NumericBox/momUpperLimit_85003dff_5w40/placeHolder", this.lang, "");
    momUpperLimit85003dff5w40TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    momHeatNumber_0ce9dbb5_sy0i_PlaceHolder = this.langService.transform("TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder", this.lang, "");
    momPage_11be0055_7p0u_PlaceHolder = this.langService.transform("TextBox/momPage_11be0055_7p0u/placeHolder", this.lang, "XXX/XXX");
    momMaterial_b1fe3831_n4yj_PlaceHolder = this.langService.transform("TextBox/momMaterial_b1fe3831_n4yj/placeHolder", this.lang, "");
    momAddTime_e9216e7c_2szl_PlaceHolder = this.langService.transform("TextBox/momAddTime_e9216e7c_2szl/placeHolder", this.lang, "");
    momInStoveTemp_38e2c512_p5j3_PlaceHolder = this.langService.transform("TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder", this.lang, "");
    momInterrogSpeed_9cd741b8_g85v_PlaceHolder = this.langService.transform("TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder", this.lang, "");
    momHoldingTime_22c11620_9ztb_PlaceHolder = this.langService.transform("TextBox/momHoldingTime_22c11620_9ztb/placeHolder", this.lang, "");
    momCoolingRate_e99389d8_afja_PlaceHolder = this.langService.transform("TextBox/momCoolingRate_e99389d8_afja/placeHolder", this.lang, "");
    momCoolingType_6ccbad9a_22sk_PlaceHolder = this.langService.transform("TextBox/momCoolingType_6ccbad9a_22sk/placeHolder", this.lang, "");
    momOutStoveTemp_4bf3905f_76in_PlaceHolder = this.langService.transform("TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder", this.lang, "");
    mompdfFile_FileName_9ea9650f_3qrl_PlaceHolder = this.langService.transform("TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder", this.lang, "");
}