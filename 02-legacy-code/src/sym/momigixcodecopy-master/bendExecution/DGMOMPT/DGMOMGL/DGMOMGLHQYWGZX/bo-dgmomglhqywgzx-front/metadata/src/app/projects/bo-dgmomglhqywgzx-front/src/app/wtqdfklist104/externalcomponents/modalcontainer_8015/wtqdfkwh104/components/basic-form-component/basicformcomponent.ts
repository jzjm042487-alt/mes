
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

import { Modalcontainer8015wtqdfkwh104BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository } from '../../models/dgmomglsymwtqdfk104repository';
import { Modalcontainer8015wtqdfkwh104LangService } from '../../lang/lang-pipe';

import { Modalcontainer8015wtqdfkwh104BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8015wtqdfkwh104BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'WTQDFKWH104-kaj7-component_wtqdfkwh104_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository },
        Modalcontainer8015wtqdfkwh104LangService,
        { provide: NAMESPACE, useValue: 'WTQDFKWH104-kaj7-component_wtqdfkwh104' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8015wtqdfkwh104BasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8015wtqdfkwh104BasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8015wtqdfkwh104BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer8015wtqdfkwh104BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x')
    momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x: LookupGridComponent;
            
    @ViewChild('momJobNumber_1ab4c28b_a46p')
    momJobNumber_1ab4c28b_a46p: LookupGridComponent;
            
    @ViewChild('momChecker_d27b6b4f_3owl')
    momChecker_d27b6b4f_3owl: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8015wtqdfkwh104BasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8015wtqdfkwh104LangService,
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
        this.componentManagerService.appendControl('momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x', this.momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x);
        this.componentManagerService.appendControl('momJobNumber_1ab4c28b_a46p', this.momJobNumber_1ab4c28b_a46p);
        this.componentManagerService.appendControl('momChecker_d27b6b4f_3owl', this.momChecker_d27b6b4f_3owl);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWorkshopIdMomWorkshopIdMomFactoryName2bad8f76f79xDialogTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_LookupEdit/momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x/dialogTitle", this.lang, "");
    momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_LookupEdit/momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x/placeHolder", this.lang, "");
    momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79xQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomJobNumber1ab4c28ba46pDialogTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_LookupEdit/momJobNumber_1ab4c28b_a46p/dialogTitle", this.lang, "");
    momJobNumber_1ab4c28b_a46p_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_LookupEdit/momJobNumber_1ab4c28b_a46p/placeHolder", this.lang, "");
    momJobNumber_1ab4c28b_a46pQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomCheckerd27b6b4f3owlDialogTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_LookupEdit/momChecker_d27b6b4f_3owl/dialogTitle", this.lang, "");
    momChecker_d27b6b4f_3owl_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_LookupEdit/momChecker_d27b6b4f_3owl/placeHolder", this.lang, "");
    momChecker_d27b6b4f_3owlQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momCheckTime_04ba981a_f1zd_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_DateBox/momCheckTime_04ba981a_f1zd/placeHolder", this.lang, "");
    momCodeNumber_a7eed045_5ee7_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_TextBox/momCodeNumber_a7eed045_5ee7/placeHolder", this.lang, "");
    momPartNumber_26ee2864_ju0j_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_TextBox/momPartNumber_26ee2864_ju0j/placeHolder", this.lang, "");
    inspectionProcess_817b23a3_81t8_PlaceHolder = this.langService.transform("modalcontainer_8015_wtqdfkwh104_TextBox/inspectionProcess_817b23a3_81t8/placeHolder", this.lang, "");
}