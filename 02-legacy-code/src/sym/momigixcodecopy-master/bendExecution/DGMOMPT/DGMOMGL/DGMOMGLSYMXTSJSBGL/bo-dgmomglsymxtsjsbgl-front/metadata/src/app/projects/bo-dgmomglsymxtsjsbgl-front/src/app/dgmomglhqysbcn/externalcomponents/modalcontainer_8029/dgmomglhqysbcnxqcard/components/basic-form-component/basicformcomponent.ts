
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

import { Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeRepository } from '../../models/dgmomhqycnxqberepository';
import { Modalcontainer8029dgmomglhqysbcnxqcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYSBCNXQCard-5tju-component_dgmomglhqysbcnxqcard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8029dgmomglhqysbcnxqcardDGMOMHQYCNXQBeRepository },
        Modalcontainer8029dgmomglhqysbcnxqcardLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYSBCNXQCard-5tju-component_dgmomglhqysbcnxqcard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer8029dgmomglhqysbcnxqcardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momStatisticalDi_2e38df15_rg80')
    momStatisticalDi_2e38df15_rg80: LookupGridComponent;
            
    @ViewChild('momWorkOrder_2811bd8e_y3vh')
    momWorkOrder_2811bd8e_y3vh: LookupGridComponent;
            
    @ViewChild('momInfoMaterial1_da3aa821_4ywv')
    momInfoMaterial1_da3aa821_4ywv: LookupGridComponent;
            
    @ViewChild('momInfoMaterial12_b8bed707_mh06')
    momInfoMaterial12_b8bed707_mh06: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8029dgmomglhqysbcnxqcardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8029dgmomglhqysbcnxqcardLangService,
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
        this.componentManagerService.appendControl('momStatisticalDi_2e38df15_rg80', this.momStatisticalDi_2e38df15_rg80);
        this.componentManagerService.appendControl('momWorkOrder_2811bd8e_y3vh', this.momWorkOrder_2811bd8e_y3vh);
        this.componentManagerService.appendControl('momInfoMaterial1_da3aa821_4ywv', this.momInfoMaterial1_da3aa821_4ywv);
        this.componentManagerService.appendControl('momInfoMaterial12_b8bed707_mh06', this.momInfoMaterial12_b8bed707_mh06);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomStatisticalDi2e38df15rg80DialogTitle = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momStatisticalDi_2e38df15_rg80/dialogTitle", this.lang, "");
    momStatisticalDi_2e38df15_rg80_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momStatisticalDi_2e38df15_rg80/placeHolder", this.lang, "");
    momStatisticalDi_2e38df15_rg80QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomWorkOrder2811bd8ey3vhDialogTitle = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momWorkOrder_2811bd8e_y3vh/dialogTitle", this.lang, "");
    momWorkOrder_2811bd8e_y3vh_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momWorkOrder_2811bd8e_y3vh/placeHolder", this.lang, "");
    momWorkOrder_2811bd8e_y3vhQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomInfoMaterial1da3aa8214ywvDialogTitle = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial1_da3aa821_4ywv/dialogTitle", this.lang, "");
    momInfoMaterial1_da3aa821_4ywv_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial1_da3aa821_4ywv/placeHolder", this.lang, "");
    momInfoMaterial1_da3aa821_4ywvQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomInfoMaterial12b8bed707mh06DialogTitle = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial12_b8bed707_mh06/dialogTitle", this.lang, "");
    momInfoMaterial12_b8bed707_mh06_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_LookupEdit/momInfoMaterial12_b8bed707_mh06/placeHolder", this.lang, "");
    momInfoMaterial12_b8bed707_mh06QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    mominfoCode_f476b6ee_9bo0_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/mominfoCode_f476b6ee_9bo0/placeHolder", this.lang, "");
    momInfoName_285cd982_fv9e_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momInfoName_285cd982_fv9e/placeHolder", this.lang, "");
    momWalkThickness1UP_617f36c3_l2pw_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness1UP_617f36c3_l2pw/placeHolder", this.lang, "");
    momWalkThickness1_e377a112_ysco_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness1_e377a112_ysco/placeHolder", this.lang, "");
    momWalkThickness2UP_7caec150_pxc0_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness2UP_7caec150_pxc0/placeHolder", this.lang, "");
    momWalkThickness2_fd996985_n6qa_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momWalkThickness2_fd996985_n6qa/placeHolder", this.lang, "");
    momDiameter1UP_b2d66cb8_hfsn_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter1UP_b2d66cb8_hfsn/placeHolder", this.lang, "");
    momDiameter1_7b6251fb_5mlw_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter1_7b6251fb_5mlw/placeHolder", this.lang, "");
    momDiameter2UP_2d06cc2c_02m4_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter2UP_2d06cc2c_02m4/placeHolder", this.lang, "");
    momDiameter2_fe3b44b5_c5kd_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momDiameter2_fe3b44b5_c5kd/placeHolder", this.lang, "");
    momBendingRa_3f579a9c_isnx_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momBendingRa_3f579a9c_isnx/placeHolder", this.lang, "");
    momBendingAn_ad52bc6f_gkwy_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momBendingAn_ad52bc6f_gkwy/placeHolder", this.lang, "");
    momTactTime_affb21e2_hv4k_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momTactTime_affb21e2_hv4k/placeHolder", this.lang, "");
    momTactTimeUP_3e58b40d_0avw_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momTactTimeUP_3e58b40d_0avw/placeHolder", this.lang, "");
    momMaximumlen1_f8409be9_b8sy_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMaximumlen1_f8409be9_b8sy/placeHolder", this.lang, "");
    momMaximumlen2_13cb6ef3_gh8s_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMaximumlen2_13cb6ef3_gh8s/placeHolder", this.lang, "");
    momMinimumlen1_2c7308eb_ddbr_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMinimumlen1_2c7308eb_ddbr/placeHolder", this.lang, "");
    momMinimumlen2_84772be2_vgag_PlaceHolder = this.langService.transform("modalcontainer_8029_dgmomglhqysbcnxqcard_TextBox/momMinimumlen2_84772be2_vgag/placeHolder", this.lang, "");
}