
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

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DGMOMGLHQYZDSSCRepository } from '../../models/dgmomglhqyzdsscrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { DIP_DATAIE_SERVICE } from '@gsp-dip/data-imp-exp';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYZDSSCRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        DIP_DATAIE_SERVICE,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz')
    flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz: LookupGridComponent;
            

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
        this.componentManagerService.appendControl('flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz', this.flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz);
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
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditflawDetectionFlawDetectionMomTsMethodb68034abu7bzDialogTitle = this.langService.transform("LookupEdit/flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz/dialogTitle", this.lang, "");
    flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz_PlaceHolder = this.langService.transform("LookupEdit/flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz/placeHolder", this.lang, "");
    flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bzQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    createInfo_CreatedOn_a98a0e49_fz99_PlaceHolder = this.langService.transform("DateBox/createInfo_CreatedOn_a98a0e49_fz99/placeHolder", this.lang, "");
    createInfo_LastChangedOn_a98a0e49_d30i_PlaceHolder = this.langService.transform("DateBox/createInfo_LastChangedOn_a98a0e49_d30i/placeHolder", this.lang, "");
    instructorType_9536972d_3vrfEnumData = [
        {
            "name": this.langService.transform("EnumField/instructorType_9536972d_3vrf/enumData/0", this.lang, "指导书"),
            "value": "0"
        },
        {
            "name": this.langService.transform("EnumField/instructorType_9536972d_3vrf/enumData/1", this.lang, "示意图"),
            "value": "1"
        }
    ];
    instructorType_9536972d_3vrf_PlaceHolder = this.langService.transform("EnumField/instructorType_9536972d_3vrf/placeHolder", this.lang, "");
    instructorCode_bb143066_2ly8_PlaceHolder = this.langService.transform("TextBox/instructorCode_bb143066_2ly8/placeHolder", this.lang, "");
    instructorName_b3f545f0_g59s_PlaceHolder = this.langService.transform("TextBox/instructorName_b3f545f0_g59s/placeHolder", this.lang, "");
    createInfo_CreatedBy_a98a0e49_fucz_PlaceHolder = this.langService.transform("TextBox/createInfo_CreatedBy_a98a0e49_fucz/placeHolder", this.lang, "");
    createInfo_LastChangedBy_a98a0e49_kk9n_PlaceHolder = this.langService.transform("TextBox/createInfo_LastChangedBy_a98a0e49_kk9n/placeHolder", this.lang, "");
}