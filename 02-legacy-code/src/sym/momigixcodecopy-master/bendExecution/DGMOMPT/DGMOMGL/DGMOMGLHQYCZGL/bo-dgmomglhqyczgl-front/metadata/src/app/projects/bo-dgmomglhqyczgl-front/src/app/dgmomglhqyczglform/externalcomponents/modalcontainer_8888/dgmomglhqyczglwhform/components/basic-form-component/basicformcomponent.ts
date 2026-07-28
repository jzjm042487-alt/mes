
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLRepository } from '../../models/dgmomglhqyczglrepository';
import { Modalcontainer8888dgmomglhqyczglwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYCZGLWHForm-i3qz-component_dgmomglhqyczglwhform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLRepository },
        Modalcontainer8888dgmomglhqyczglwhformLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYCZGLWHForm-i3qz-component_dgmomglhqyczglwhform' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
]
})
export class Modalcontainer8888dgmomglhqyczglwhformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momMaterialPage_fc693282_w4h8')
    momMaterialPage_fc693282_w4h8: LookupGridComponent;
            
    @ViewChild('momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj')
    momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8888dgmomglhqyczglwhformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8888dgmomglhqyczglwhformLangService,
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
        this.componentManagerService.appendControl('momMaterialPage_fc693282_w4h8', this.momMaterialPage_fc693282_w4h8);
        this.componentManagerService.appendControl('momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj', this.momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj);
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomMaterialPagefc693282w4h8DialogTitle = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momMaterialPage_fc693282_w4h8/dialogTitle", this.lang, "");
    momMaterialPage_fc693282_w4h8_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momMaterialPage_fc693282_w4h8/placeHolder", this.lang, "");
    momMaterialPage_fc693282_w4h8QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomWorkshopMomWorkshopMomFactoryNamed3fb4bd9rbcjDialogTitle = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/dialogTitle", this.lang, "");
    momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/placeHolder", this.lang, "");
    momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcjQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momIsYDCheck_db38b8bd_b2nbEnumData = [
        {
            "name": this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_RadioGroup/momIsYDCheck_db38b8bd_b2nb/0", this.lang, "否"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_RadioGroup/momIsYDCheck_db38b8bd_b2nb/1", this.lang, "是"),
            "value": "1"
        }
    ]

    momHardnessTop_a3e00ce0_gbme_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_NumericBox/momHardnessTop_a3e00ce0_gbme/placeHolder", this.lang, "");
    momHardnessTopA3e00ce0GbmeTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHardnessBot_2badfb44_g1ec_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_NumericBox/momHardnessBot_2badfb44_g1ec/placeHolder", this.lang, "");
    momHardnessBot2badfb44G1ecTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHardnessBc_05d80b4e_u4ku_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_NumericBox/momHardnessBc_05d80b4e_u4ku/placeHolder", this.lang, "");
    momHardnessBc05d80b4eU4kuTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momMaterialType_641f9b58_kkelEnumData = [
        {
            "name": this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_EnumField/momMaterialType_641f9b58_kkel/enumData/0", this.lang, "合金钢"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_EnumField/momMaterialType_641f9b58_kkel/enumData/1", this.lang, "非合金钢"),
            "value": "1"
        }
    ];
    momMaterialType_641f9b58_kkel_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_EnumField/momMaterialType_641f9b58_kkel/placeHolder", this.lang, "");
    momMaterialQuality_2acf8892_9bl9_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momMaterialQuality_2acf8892_9bl9/placeHolder", this.lang, "");
    momMark_c343704b_1ibd_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momMark_c343704b_1ibd/placeHolder", this.lang, "");
    momSpecifiCations_b656f7af_jzt5_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momSpecifiCations_b656f7af_jzt5/placeHolder", this.lang, "");
    momGroove_0a79c11d_8x9z_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momGroove_0a79c11d_8x9z/placeHolder", this.lang, "");
    momYTHMaterial_4edd080e_c42i_PlaceHolder = this.langService.transform("modalcontainer_8888_dgmomglhqyczglwhform_TextBox/momYTHMaterial_4edd080e_c42i/placeHolder", this.lang, "");
}