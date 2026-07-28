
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

import { Modalcontainer1186ydyszwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZRepository } from '../../models/dgmomglsymydyszrepository';
import { Modalcontainer1186ydyszwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer1186ydyszwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer1186ydyszwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'YDYSZWH-al2l-component_ydyszwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZRepository },
        Modalcontainer1186ydyszwhLangService,
        { provide: NAMESPACE, useValue: 'YDYSZWH-al2l-component_ydyszwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer1186ydyszwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer1186ydyszwhBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer1186ydyszwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
]
})
export class Modalcontainer1186ydyszwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s')
    momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s: LookupGridComponent;
            
    @ViewChild('momJobNumber_153ddf27_1ti1')
    momJobNumber_153ddf27_1ti1: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer1186ydyszwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1186ydyszwhLangService,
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
        this.componentManagerService.appendControl('momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s', this.momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s);
        this.componentManagerService.appendControl('momJobNumber_153ddf27_1ti1', this.momJobNumber_153ddf27_1ti1);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_1186_ydyszwh_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_1186_ydyszwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomCZGLIDMomCZGLIDMomMaterialQualitybc065ba0bb8sDialogTitle = this.langService.transform("modalcontainer_1186_ydyszwh_LookupEdit/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/dialogTitle", this.lang, "");
    momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_LookupEdit/momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s/placeHolder", this.lang, "");
    momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8sQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomJobNumber153ddf271ti1DialogTitle = this.langService.transform("modalcontainer_1186_ydyszwh_LookupEdit/momJobNumber_153ddf27_1ti1/dialogTitle", this.lang, "");
    momJobNumber_153ddf27_1ti1_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_LookupEdit/momJobNumber_153ddf27_1ti1/placeHolder", this.lang, "");
    momJobNumber_153ddf27_1ti1QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momOutsideDiameter_6765a78b_r8z8_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_NumericBox/momOutsideDiameter_6765a78b_r8z8/placeHolder", this.lang, "");
    momOutsideDiameter6765a78bR8z8TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momWallThickness_c2249503_4ppg_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_NumericBox/momWallThickness_c2249503_4ppg/placeHolder", this.lang, "");
    momWallThicknessC22495034ppgTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHardnessBc_c0587ab3_14cr_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_NumericBox/momHardnessBc_c0587ab3_14cr/placeHolder", this.lang, "");
    momHardnessBcC0587ab314crTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHardnessBot_f29ea101_0vi4_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_NumericBox/momHardnessBot_f29ea101_0vi4/placeHolder", this.lang, "");
    momHardnessBotF29ea1010vi4TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momHardnessTop_cbad7499_uxgm_PlaceHolder = this.langService.transform("modalcontainer_1186_ydyszwh_NumericBox/momHardnessTop_cbad7499_uxgm/placeHolder", this.lang, "");
    momHardnessTopCbad7499UxgmTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
}