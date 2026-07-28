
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

import { Modalcontainer3678pcsjwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository } from '../../models/dgmomglsympcjcsjwhrepository';
import { Modalcontainer3678pcsjwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer3678pcsjwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer3678pcsjwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer3678pcsjwhmomPartTypeMomPartTypeMomPartTypeLookupPickingHandler } from '../../viewmodels/handlers/momparttypemomparttypemomparttypelookuppickinghandler';
import { Modalcontainer3678pcsjwhmomStartProcessMomStartProcessMomProcessNameLookupPickingHandler } from '../../viewmodels/handlers/momstartprocessmomstartprocessmomprocessnamelookuppickinghandler';
import { Modalcontainer3678pcsjwhmomEndProcessMomEndProcessMomProcessNameLookupPickingHandler } from '../../viewmodels/handlers/momendprocessmomendprocessmomprocessnamelookuppickinghandler';
import { Modalcontainer3678pcsjwhmomWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChangedHandler } from '../../viewmodels/handlers/momworkshopidmomworkshopidmomfactorynamefieldvaluechangedhandler';
import { Modalcontainer3678pcsjwhmomPartTypeMomPartTypeMomPartTypeFieldValueChangedHandler } from '../../viewmodels/handlers/momparttypemomparttypemomparttypefieldvaluechangedhandler';
import { PCSJWHFrmControllerService as PCSJWHFrmControllerService1 } from '../../services/pcsjwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PCSJWH-kpgf-component_pcsjwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHRepository },
        Modalcontainer3678pcsjwhLangService,
        { provide: NAMESPACE, useValue: 'PCSJWH-kpgf-component_pcsjwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer3678pcsjwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3678pcsjwhBasicFormViewmodelUIState },
        PCSJWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer3678pcsjwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhmomPartTypeMomPartTypeMomPartTypeLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhmomStartProcessMomStartProcessMomProcessNameLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhmomEndProcessMomEndProcessMomProcessNameLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhmomWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3678pcsjwhmomPartTypeMomPartTypeMomPartTypeFieldValueChangedHandler, multi: true },
        ]
})
export class Modalcontainer3678pcsjwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8')
    momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8: LookupGridComponent;
            
    @ViewChild('momPartType_MomPartType_MomPartType_4b43e657_80zp')
    momPartType_MomPartType_MomPartType_4b43e657_80zp: LookupGridComponent;
            
    @ViewChild('momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp')
    momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp: LookupGridComponent;
            
    @ViewChild('momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo')
    momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer3678pcsjwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3678pcsjwhLangService,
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
        this.componentManagerService.appendControl('momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8', this.momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8);
        this.componentManagerService.appendControl('momPartType_MomPartType_MomPartType_4b43e657_80zp', this.momPartType_MomPartType_MomPartType_4b43e657_80zp);
        this.componentManagerService.appendControl('momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp', this.momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp);
        this.componentManagerService.appendControl('momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo', this.momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo);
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
    momPartTypeMomPartTypeMomPartType4b43e65780zpLookupPicking = (data) => {
        return this.viewModel.momPartTypeMomPartTypeMomPartTypeLookupPicking.call(this, data);
    }; 
    momStartProcessMomStartProcessMomProcessName964482b4E8hpLookupPicking = (data) => {
        return this.viewModel.momStartProcessMomStartProcessMomProcessNameLookupPicking.call(this, data);
    }; 
    momEndProcessMomEndProcessMomProcessNameB4c6b2166mzoLookupPicking = (data) => {
        return this.viewModel.momEndProcessMomEndProcessMomProcessNameLookupPicking.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_3678_pcsjwh_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_3678_pcsjwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWorkShopIdMomWorkShopIdMomFactoryNamea6911a83p0v8DialogTitle = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/dialogTitle", this.lang, "");
    momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8_PlaceHolder = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8/placeHolder", this.lang, "");
    momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomPartTypeMomPartTypeMomPartType4b43e65780zpDialogTitle = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momPartType_MomPartType_MomPartType_4b43e657_80zp/dialogTitle", this.lang, "");
    momPartType_MomPartType_MomPartType_4b43e657_80zp_PlaceHolder = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momPartType_MomPartType_MomPartType_4b43e657_80zp/placeHolder", this.lang, "");
    momPartType_MomPartType_MomPartType_4b43e657_80zpQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomStartProcessMomStartProcessMomProcessName964482b4e8hpDialogTitle = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp/dialogTitle", this.lang, "");
    momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp_PlaceHolder = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp/placeHolder", this.lang, "");
    momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hpQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomEndProcessMomEndProcessMomProcessNameb4c6b2166mzoDialogTitle = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo/dialogTitle", this.lang, "");
    momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo_PlaceHolder = this.langService.transform("modalcontainer_3678_pcsjwh_LookupEdit/momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo/placeHolder", this.lang, "");
    momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzoQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momProcessName_5eadaf40_yftr_PlaceHolder = this.langService.transform("modalcontainer_3678_pcsjwh_TextBox/momProcessName_5eadaf40_yftr/placeHolder", this.lang, "");
    momProductTime_9ce4cbdd_lwu5_PlaceHolder = this.langService.transform("modalcontainer_3678_pcsjwh_TextBox/momProductTime_9ce4cbdd_lwu5/placeHolder", this.lang, "");
}