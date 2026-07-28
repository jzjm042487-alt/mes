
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
import { DGMOMGLSYMXTSJSBTZRepository } from '../../models/dgmomglsymxtsjsbtzrepository';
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
        { provide: Repository, useExisting: DGMOMGLSYMXTSJSBTZRepository },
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
    @ViewChild('momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p')
    momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p: LookupGridComponent;
            
    @ViewChild('momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8')
    momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8: LookupGridComponent;
            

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
        this.componentManagerService.appendControl('momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p', this.momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p);
        this.componentManagerService.appendControl('momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8', this.momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8);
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
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomproductionineMomproductionineMomLineName640ed0c6nk0pDialogTitle = this.langService.transform("LookupEdit/momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p/dialogTitle", this.lang, "");
    momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p_PlaceHolder = this.langService.transform("LookupEdit/momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p/placeHolder", this.lang, "");
    momproductionine_Momproductionine_MomLineName_640ed0c6_nk0pQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomWorkshopMomWorkshopMomFactoryName8f5e9c839zx8DialogTitle = this.langService.transform("LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8/dialogTitle", this.lang, "");
    momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8_PlaceHolder = this.langService.transform("LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8/placeHolder", this.lang, "");
    momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    processingArea_f1724cf8_tcolEnumData = [
        {
            "name": this.langService.transform("EnumField/processingArea_f1724cf8_tcol/enumData/0", this.lang, "精加工"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("EnumField/processingArea_f1724cf8_tcol/enumData/1", this.lang, "粗加工"),
            "value": "1",
            "disabled": false
        }
    ];
    processingArea_f1724cf8_tcol_PlaceHolder = this.langService.transform("EnumField/processingArea_f1724cf8_tcol/placeHolder", this.lang, "");
    momEquipmentNumber_9c20f833_yzxi_PlaceHolder = this.langService.transform("TextBox/momEquipmentNumber_9c20f833_yzxi/placeHolder", this.lang, "");
    momTypeNumber_8365f274_47pp_PlaceHolder = this.langService.transform("TextBox/momTypeNumber_8365f274_47pp/placeHolder", this.lang, "");
    momEquipmentName_cfdb8a32_3srl_PlaceHolder = this.langService.transform("TextBox/momEquipmentName_cfdb8a32_3srl/placeHolder", this.lang, "");
    momTypeName_a0b69b13_gvaq_PlaceHolder = this.langService.transform("TextBox/momTypeName_a0b69b13_gvaq/placeHolder", this.lang, "");
    momSpecificationModel_c806a6cc_e9pd_PlaceHolder = this.langService.transform("TextBox/momSpecificationModel_c806a6cc_e9pd/placeHolder", this.lang, "");
    momEquipmentPrimarySecondary_2445bd6c_0qx0_PlaceHolder = this.langService.transform("TextBox/momEquipmentPrimarySecondary_2445bd6c_0qx0/placeHolder", this.lang, "");
    momInstallationLocation_78550b8b_yac5_PlaceHolder = this.langService.transform("TextBox/momInstallationLocation_78550b8b_yac5/placeHolder", this.lang, "");
    momDeviceStatus_2f9f8156_a8ea_PlaceHolder = this.langService.transform("TextBox/momDeviceStatus_2f9f8156_a8ea/placeHolder", this.lang, "");
    momFunctionLocation_1b933288_hxd6_PlaceHolder = this.langService.transform("TextBox/momFunctionLocation_1b933288_hxd6/placeHolder", this.lang, "");
}