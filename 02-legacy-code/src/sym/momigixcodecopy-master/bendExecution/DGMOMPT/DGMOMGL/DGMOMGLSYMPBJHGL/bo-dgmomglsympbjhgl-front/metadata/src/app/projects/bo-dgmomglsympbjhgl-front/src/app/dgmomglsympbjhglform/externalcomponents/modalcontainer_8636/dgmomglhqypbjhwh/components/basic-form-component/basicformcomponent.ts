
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

import { Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLRepository } from '../../models/dgmomglsympbjhglrepository';
import { Modalcontainer8636dgmomglhqypbjhwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHqyPBJHWH-2zyf-component_dgmomglhqypbjhwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8636dgmomglhqypbjhwhDGMOMGLSYMPBJHGLRepository },
        Modalcontainer8636dgmomglhqypbjhwhLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHqyPBJHWH-2zyf-component_dgmomglhqypbjhwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
]
})
export class Modalcontainer8636dgmomglhqypbjhwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momAffiliatedFactory_68912123_f5lz')
    momAffiliatedFactory_68912123_f5lz: LookupGridComponent;
            
    @ViewChild('momNameSchedulingTeam_afbaa411_rjid')
    momNameSchedulingTeam_afbaa411_rjid: LookupGridComponent;
            
    @ViewChild('momShiftScheduling_4356e077_wiy7')
    momShiftScheduling_4356e077_wiy7: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8636dgmomglhqypbjhwhLangService,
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
        this.componentManagerService.appendControl('momAffiliatedFactory_68912123_f5lz', this.momAffiliatedFactory_68912123_f5lz);
        this.componentManagerService.appendControl('momNameSchedulingTeam_afbaa411_rjid', this.momNameSchedulingTeam_afbaa411_rjid);
        this.componentManagerService.appendControl('momShiftScheduling_4356e077_wiy7', this.momShiftScheduling_4356e077_wiy7);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomAffiliatedFactory68912123f5lzDialogTitle = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momAffiliatedFactory_68912123_f5lz/dialogTitle", this.lang, "");
    momAffiliatedFactory_68912123_f5lz_PlaceHolder = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momAffiliatedFactory_68912123_f5lz/placeHolder", this.lang, "");
    momAffiliatedFactory_68912123_f5lzQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomNameSchedulingTeamafbaa411rjidDialogTitle = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momNameSchedulingTeam_afbaa411_rjid/dialogTitle", this.lang, "");
    momNameSchedulingTeam_afbaa411_rjid_PlaceHolder = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momNameSchedulingTeam_afbaa411_rjid/placeHolder", this.lang, "");
    momNameSchedulingTeam_afbaa411_rjidQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomShiftScheduling4356e077wiy7DialogTitle = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momShiftScheduling_4356e077_wiy7/dialogTitle", this.lang, "");
    momShiftScheduling_4356e077_wiy7_PlaceHolder = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_LookupEdit/momShiftScheduling_4356e077_wiy7/placeHolder", this.lang, "");
    momShiftScheduling_4356e077_wiy7QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momRosterName_e8180919_wi52_PlaceHolder = this.langService.transform("modalcontainer_8636_dgmomglhqypbjhwh_TextBox/momRosterName_e8180919_wi52/placeHolder", this.lang, "");
}